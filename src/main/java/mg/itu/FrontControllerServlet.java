package mg.itu;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.util.List;
import java.util.ArrayList;
import mg.itu.util.Utils;

public class FrontControllerServlet extends HttpServlet {
        private List<String> listController;

    public void init() throws ServletException {

        listController = new ArrayList<>();

        try {
            ServletContext context = getServletContext();

            // Option 1: Vérifier si le Listener a déjà initialisé la liste
            @SuppressWarnings("unchecked")
            List<String> listenerControllers = (List<String>) context.getAttribute("listController");
            
            if (listenerControllers != null && !listenerControllers.isEmpty()) {
                listController = listenerControllers;
                System.out.println("Controllers récupérés depuis le Listener: " + listController);
            } else {
                // Option 2: Initialisation via init()
                String basePackage = context.getInitParameter("controllerPackage");
                String path = basePackage.replace('.', '/');
                String realPath = context.getRealPath("/WEB-INF/classes/" + path);

                System.out.println("Initialisation via init() - Package: " + basePackage);
                
                // Scanner toutes les classes du package
                List<String> allClasses = Utils.getListClass(basePackage, realPath);
                System.out.println("Toutes les classes trouvées: " + allClasses);
                
                // Scanner les classes avec @Controller
                listController = Utils.getClassThatHasThisAnnotation(
                    basePackage, 
                    realPath, 
                    mg.itu.annotation.Controller.class
                );
                
                System.out.println("Controllers trouvés: " + listController);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        PrintWriter out = response.getWriter();
        
        out.println("<h1>Liste des Controllers</h1>");
        out.println("<ul>");
        
        for (String controller : listController) {
            out.println("<li>" + controller + "</li>");
        }
        
        out.println("</ul>");
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        processRequest(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        processRequest(request, response);
    }
}