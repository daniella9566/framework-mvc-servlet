package mg.itu;

import java.io.*;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.util.*;

import mg.itu.mapping.*;
import mg.itu.util.*;
import mg.itu.view.*;
import mg.itu.annotation.Auth;
import mg.itu.annotation.ResponseBody;
import mg.itu.json.JsonUtil;
import mg.itu.upload.UploadedFile;
import mg.itu.session.MySession;
import mg.itu.model.User;

public class FrontControllerServlet extends HttpServlet {

    private Map<UrlMethod, Mapping> urlMappings;
    private Object springContext;
    private String cleAuthentification;  
    private String cleRole;  

    public void init() throws ServletException {
        try {
            ServletContext context = getServletContext();

            // Récupérer les mappings depuis le ServletContext (initialisé par le Listener)
            @SuppressWarnings("unchecked")
            Map<UrlMethod, Mapping> listenerMappings = 
                (Map<UrlMethod, Mapping>) context.getAttribute("urlMappings");
            
            if (listenerMappings != null && !listenerMappings.isEmpty()) {
                urlMappings = listenerMappings;
                System.out.println("Mappings récupérés depuis le Listener: " + urlMappings.keySet());
            } else {
                throw new ServletException(
                    "Aucun mapping trouvé dans le ServletContext. Vérifie que le Listener s'est bien exécuté.");
            }

            springContext = context.getAttribute("springContext");
            cleAuthentification = context.getInitParameter("variable-authentification-check");
            cleRole = context.getInitParameter("variable-role-check");

        } catch (ServletException e) {
            throw e;
        } catch (Exception e) {
            throw new ServletException("Erreur d'initialisation du FrontController", e);
        }
    }

    protected void processRequest(HttpServletRequest request,
                                  HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        try {
            String uri = request.getRequestURI();
            String contextPath = request.getContextPath();
            uri = uri.substring(contextPath.length());

            String httpMethod = request.getMethod();
            UrlMethod key = new UrlMethod(uri, httpMethod);
            Mapping m = urlMappings.get(key);

            if (m == null) {
                throw new MappingNotFoundException(
                        "Aucune mapping trouvé pour URL = " + uri + " et method = " + httpMethod
                );
            }

            invoquer(m, request, response, out);

        } catch (MappingNotFoundException e) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            out.println("<h2 style='color:red'>ERROR 404</h2>");
            out.println("<pre>" + echapperHtml(e.getMessage()) + "</pre>");

        } catch (AuthentificationException e) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            out.println("<h2 style='color:red'>ERROR 401</h2>");
            out.println("<pre>" + echapperHtml(e.getMessage()) + "</pre>");
        } catch (AutorisationException e) {
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            out.println("<h2 style='color:red'>ERROR 403</h2>");
            out.println("<pre>" + echapperHtml(e.getMessage()) + "</pre>");
        }catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.println("<h2 style='color:red'>ERROR SYSTEM</h2>");
            out.println("<pre>" + echapperHtml(e.getMessage()) + "</pre>");
            e.printStackTrace();
        }
    }

    private void invoquer(Mapping mapping, HttpServletRequest request,
                           HttpServletResponse response, PrintWriter out) throws Exception {

        Object instance = ControllerFactory.getInstance().getControleur(mapping.getClasse());
        Method methode = mapping.getMethode();

        Auth auth = methode.getAnnotation(Auth.class);
        if (auth != null) {
            verifierAuthentification(request, auth);
        }

        Object[] arguments = creerArguments(methode, springContext, request);
        Object resultat = methode.invoke(instance, arguments);

        // Recopie la MySession du développeur dans la vraie HttpSession
        for (Object arg : arguments) {
            if (arg instanceof MySession) {
                sauvegarderSession((MySession) arg, request);
            }
        }

        // Si @ResponseBody est présente, retourner du JSON
        if (methode.isAnnotationPresent(ResponseBody.class)) {
            response.setContentType("application/json;charset=UTF-8");
            out.print(JsonUtil.toJson(resultat));
            return;
        }

        // Si un Model a été passé en paramètre, ajouter ses attributs au ModelAndView
        if (resultat instanceof ModelAndView) {
            ModelAndView mv = (ModelAndView) resultat;

            if (mv.getNom_vue().startsWith("redirect:")) {
                String url = mv.getNom_vue().substring("redirect:".length());
                response.sendRedirect(request.getContextPath() + url);
                return;
            }

            for (Object arg : arguments) {
                if (arg instanceof Model) {
                    Model model = (Model) arg;
                    for (Map.Entry<String, Object> entry : model.getAttributes().entrySet()) {
                        mv.addAttribut(entry.getKey(), entry.getValue());
                    }
                }
            }

            ViewResolver viewResolver = new ViewResolver();
            viewResolver.setNom_vue(mv.getNom_vue());
            viewResolver.setPrefix_vue(getServletContext().getInitParameter("prefixVue"));
            viewResolver.setExtension_vue(getServletContext().getInitParameter("suffixVue"));

            for (Map.Entry<String, Object> entry : mv.getAttributs().entrySet()) {
                request.setAttribute(entry.getKey(), entry.getValue());
            }

            RequestDispatcher dispatcher = request.getRequestDispatcher(viewResolver.getCheminCompletVue());
            dispatcher.forward(request, response);

        }
    }

    private Object[] creerArguments(Method methode, Object springContext, HttpServletRequest request)
            throws Exception {

        Parameter[] parametres = methode.getParameters();
        Object[] arguments = new Object[parametres.length];

        for (int i = 0; i < parametres.length; i++) {
            Parameter p = parametres[i];
            Class<?> type = p.getType();

            // Spring context
            if (springContext != null && type.isAssignableFrom(springContext.getClass())) {
                arguments[i] = springContext;
            }
            // HttpServletRequest
            else if (type == HttpServletRequest.class) {
                arguments[i] = request;
            }
            // HttpSession
            else if (type == HttpSession.class) {
                arguments[i] = request.getSession();
            }
            // Model
            else if (type == Model.class) {
                arguments[i] = new Model();
            }
            // MySession
            else if (type == MySession.class) {
                arguments[i] = chargerSession(request);
            }
            // User
            else if (type == User.class) {
                arguments[i] = chargerUser(request);
            }
            // UploadedFile
            else if (type == UploadedFile.class) {
                arguments[i] = lireFichier(request, p.getName());
            }
            // Types simples
            else if (estTypeSimple(type)) {
                arguments[i] = convertir(request.getParameter(p.getName()), type);
            }
            // Objet (POJO) binding
            else {
                arguments[i] = construireObjet(type, p.getName(), request);
            }
        }
        return arguments;
    }

    private UploadedFile lireFichier(HttpServletRequest request, String champ) throws Exception {

        // pas un formulaire multipart : pas de fichier
        String ct = request.getContentType();
        if (ct == null || !ct.toLowerCase().startsWith("multipart/")) {
            return null;
        }

        Part part = request.getPart(champ);   // "champ" = name="..." de l'input file
        if (part == null || part.getSize() == 0) {
            return null;   // aucun fichier choisi
        }

        String nom = part.getSubmittedFileName();
        if (nom == null || nom.isEmpty()) {
            return null;
        }

        byte[] contenu;
        try (InputStream in = part.getInputStream()) {
            contenu = in.readAllBytes();
        }

        return new UploadedFile(nom, part.getContentType(), contenu);
    }

    // formulaire simple objet
    private boolean estTypeSimple(Class<?> t) {
        return t == String.class
                || t.isPrimitive()
                || t == Integer.class || t == Long.class
                || t == Double.class || t == Float.class
                || t == Boolean.class;
    }

    /** Transforme le text form par methode azo */
    private Object convertir(String valeur, Class<?> type) {

        if (type == String.class) {
            return valeur;
        }

        // champ absent ou vide
        if (valeur == null || valeur.trim().isEmpty()) {
            if (type == int.class) return 0;
            if (type == long.class) return 0L;
            if (type == double.class) return 0.0;
            if (type == float.class) return 0f;
            if (type == boolean.class) return false;
            return null;
        }

        valeur = valeur.trim();

        if (type == int.class || type == Integer.class) return Integer.parseInt(valeur);
        if (type == long.class || type == Long.class) return Long.parseLong(valeur);
        if (type == double.class || type == Double.class) return Double.parseDouble(valeur);
        if (type == float.class || type == Float.class) return Float.parseFloat(valeur);
        if (type == boolean.class || type == Boolean.class) {
            return valeur.equalsIgnoreCase("true") || valeur.equals("on") || valeur.equals("1");
        }
        return null;
    }

    private Object construireObjet(Class<?> classe, String nomParam, HttpServletRequest request)
            throws Exception {

        Object objet = classe.getDeclaredConstructor().newInstance();

        for (Method m : classe.getMethods()) {

            if (!m.getName().startsWith("set") || m.getName().length() <= 3
                    || m.getParameterCount() != 1) {
                continue;
            }

            Class<?> typeChamp = m.getParameterTypes()[0];
            if (!estTypeSimple(typeChamp)) {
                continue;
            }

            // setNom -> "nom"
            String champ = Character.toLowerCase(m.getName().charAt(3)) + m.getName().substring(4);

            String valeur = request.getParameter(nomParam + "." + champ);   // ex: emp.nom
            if (valeur == null) {
                valeur = request.getParameter(champ);                       // ex: nom
            }
            if (valeur == null) {
                continue;
            }

            m.invoke(objet, convertir(valeur, typeChamp));
        }
        return objet;
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        processRequest(req, res);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        processRequest(req, res);
    }

    private void verifierAuthentification(HttpServletRequest request, Auth auth) {

        if (cleAuthentification == null || cleAuthentification.trim().isEmpty()) {
            throw new IllegalStateException(
                    "Methode @Auth utilisee mais le parametre 'variable-authentification-check' "
                            + "est absent ou vide dans web.xml");
        }

        HttpSession httpSession = request.getSession(false);

        // 1) l'authentification
        if (httpSession == null || httpSession.getAttribute(cleAuthentification) == null) {
            throw new AuthentificationException(
                    "Authentification requise : connectez-vous avant d'acceder a cette page");
        }

        // 2) le role (si @Auth(role=...))
        String[] rolesAutorises = auth.role();
        if (rolesAutorises.length == 0) {
            return;   // @Auth simple : etre connecte suffit
        }

        if (cleRole == null || cleRole.trim().isEmpty()) {
            throw new IllegalStateException(
                    "@Auth(role=...) utilise mais le parametre 'variable-role-check' "
                            + "est absent ou vide dans web.xml");
        }

        Object userObj = httpSession.getAttribute(cleRole);
        
        // Si l'objet en session est un User, utiliser ses méthodes
        if (userObj instanceof User) {
            User user = (User) userObj;
            if (user.hasAnyRole(rolesAutorises)) {
                return;   // role accepte
            }
            throw new AutorisationException(
                    "Acces refuse : roles requis = " + Arrays.toString(rolesAutorises)
                            + ", vos roles = " + Arrays.toString(user.getRoles()));
        }
        
        // Compatibilité avec l'ancien système (String simple)
        if (userObj != null) {
            for (String role : rolesAutorises) {
                if (role.equals(userObj.toString())) {
                    return;   // role accepte
                }
            }
        }

        throw new AutorisationException(
                "Acces refuse : role requis = " + Arrays.toString(rolesAutorises)
                        + ", votre role = " + userObj);
    }
    /** HttpSession -> MySession (copie). */
    private MySession chargerSession(HttpServletRequest request) {
        HttpSession httpSession = request.getSession();   // la crée si elle n'existe pas
        MySession session = new MySession();

        Enumeration<String> noms = httpSession.getAttributeNames();
        while (noms.hasMoreElements()) {
            String nom = noms.nextElement();
            session.ajouter(nom, httpSession.getAttribute(nom));
        }
        return session;
    }

    /** MySession -> HttpSession (copie, suppressions comprises). */
    private void sauvegarderSession(MySession session, HttpServletRequest request) {
        HttpSession httpSession = request.getSession();

        // retirer les cles que le controller a supprimees
        List<String> aSupprimer = new ArrayList<>();
        Enumeration<String> noms = httpSession.getAttributeNames();
        while (noms.hasMoreElements()) {
            String nom = noms.nextElement();
            if (!session.contient(nom)) {
                aSupprimer.add(nom);
            }
        }
        for (String nom : aSupprimer) {
            httpSession.removeAttribute(nom);
        }

        // ecrire les cles ajoutees ou modifiees
        for (Map.Entry<String, Object> e : session.getDonnees().entrySet()) {
            httpSession.setAttribute(e.getKey(), e.getValue());
        }
    }

    /** Charger User depuis la session. */
    private User chargerUser(HttpServletRequest request) {
        HttpSession httpSession = request.getSession(false);
        if (httpSession == null) {
            return null;
        }
        Object userObj = httpSession.getAttribute(cleRole);
        if (userObj instanceof User) {
            return (User) userObj;
        }
        return null;
    }

    /** Echappe les caracteres speciaux HTML (evite l'injection dans les pages d'erreur). */
    private static String echapperHtml(String texte) {
        if (texte == null) {
            return "";
        }
        return texte.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}
