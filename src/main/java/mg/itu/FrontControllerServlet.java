package mg.itu;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import mg.itu.mapping.Mapping;
import mg.itu.util.ControllerScanner;

public class FrontControllerServlet extends HttpServlet {
        private List<String> listController;
        private Map<String, Mapping> urlMappings;

    public void init() throws ServletException {

        listController = new ArrayList<>();
        urlMappings = new HashMap<>();

        try {

            ServletContext context = getServletContext();
            String basePackage = context.getInitParameter("controllerPackage");

            String path = basePackage.replace('.', '/');
            String realPath = context.getRealPath("/WEB-INF/classes/" + path);

            ControllerScanner scanner =
                new ControllerScanner(basePackage, realPath);

            listController = scanner.getListController();
            urlMappings = scanner.getUrlMappings();

            System.out.println("Controllers = " + listController);
            System.out.println("Mappings = " + urlMappings.keySet());

        } catch (Exception e) {
            throw new ServletException("Erreur d'initialisation du FrontController", e);
        }
    }
    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        PrintWriter out = response.getWriter();
        String uri = request.getRequestURI().replace(request.getContextPath(), "");

        Mapping m = urlMappings.get(uri);

        out.println("<h2>URL = " + uri + "</h2>");

        if (m != null) {
            try {
                out.println("<p>Controller = " + m.getClassName() + "</p>");
                out.println("<p>Methode = " + m.getMethodName() + "</p>");
            } catch (Exception e) {
                out.println("<p>Erreur: Controller ou méthode inconnu</p>");
                throw new ServletException("Controller ou méthode inconnu pour l'URL: " + uri, e);
            }
        } else {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            out.println("<p>404 - mapping introuvable</p>");
            out.println("<h3>Liste des URLs disponibles:</h3>");
            out.println("<ul>");
            for (String url : urlMappings.keySet()) {
                Mapping mapping = urlMappings.get(url);
                out.println("<li><b>" + url + "</b> -> " + mapping.getClassName() + " : " + mapping.getMethodName() + "</li>");
            }
            out.println("</ul>");
        }

    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        processRequest(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        processRequest(request, response);
    }
}