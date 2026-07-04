package mg.itu;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.util.*;
import java.lang.reflect.Method;

import mg.itu.mapping.*;
import mg.itu.util.*;
import mg.itu.controller.*;

public class FrontControllerServlet extends HttpServlet {

    private Map<UrlMethod, Mapping> urlMappings;

    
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
                // Fallback: initialisation via init() si le Listener n'a pas fonctionné
                System.out.println("Listener non initialisé, fallback vers init()");
                String basePackage = context.getInitParameter("controllerPackage");
                String path = basePackage.replace('.', '/');
                String realPath = context.getRealPath("/WEB-INF/classes/" + path);

                ControllerScanner scanner = new ControllerScanner(basePackage, realPath);
                urlMappings = scanner.getUrlMappings();

                System.out.println("Mappings chargés via init(): " + urlMappings.keySet());
            }

        } catch (Exception e) {
            throw new ServletException("Erreur d'initialisation du FrontController", e);
        }
    }


    protected void processRequest(HttpServletRequest request,
                                  HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {

            // URL propre
            String uri = request.getRequestURI();
            String contextPath = request.getContextPath();

            uri = uri.substring(contextPath.length());

            String httpMethod = request.getMethod();

            UrlMethod key = new UrlMethod(uri, httpMethod);

            Mapping m = urlMappings.get(key);

            // mapping introuvable => exception
            if (m == null) {
                throw new MappingNotFoundException(
                        "Aucune mapping trouvé pour URL = "
                                + uri + " et method = " + httpMethod
                );
            }

            // affichage si OK
            out.println("<h2>URL = " + uri + "</h2>");
            out.println("<p>HTTP Method = " + httpMethod + "</p>");
            out.println("<p>Controller = " + m.getClassName() + "</p>");
            out.println("<p>Methode = " + m.getMethodName() + "</p>");
            
            // Appeler la méthode du controller par réflexion
            try {
                Class<?> controllerClass = Class.forName(m.getClassName());
                Object controllerInstance = controllerClass.getDeclaredConstructor().newInstance();
                Method controllerMethod = controllerClass.getDeclaredMethod(m.getMethodName());
                controllerMethod.invoke(controllerInstance);
                out.println("<p style='color:green'>Méthode exécutée avec succès (voir console)</p>");
            } catch (Exception e) {
                out.println("<p style='color:red'>Erreur lors de l'exécution de la méthode: " + e.getMessage() + "</p>");
                e.printStackTrace();
            }

        } catch (MappingNotFoundException e) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            out.println("<h2 style='color:red'>ERROR 404</h2>");
            out.println("<pre>" + e.getMessage() + "</pre>");
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.println("<h2 style='color:red'>ERROR SYSTEM</h2>");
            out.println("<pre>" + e.getMessage() + "</pre>");
        }
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        processRequest(req, res);
    }


    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        processRequest(req, res);
    }
}