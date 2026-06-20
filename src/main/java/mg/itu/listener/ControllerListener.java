package mg.itu.listener;

import jakarta.servlet.*;
import mg.itu.util.Utils;
import java.util.List;

public class ControllerListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ServletContext context = sce.getServletContext();
        
        try {
            String basePackage = context.getInitParameter("controllerPackage");
            String path = basePackage.replace('.', '/');
            String realPath = context.getRealPath("/WEB-INF/classes/" + path);
            
            System.out.println("=== ControllerListener: Démarrage de l'application ===");
            System.out.println("Package à scanner: " + basePackage);
            System.out.println("Chemin réel: " + realPath);
            
            // Scanner toutes les classes du package
            List<String> allClasses = Utils.getListClass(basePackage, realPath);
            System.out.println("Nombre total de classes trouvées: " + allClasses.size());
            
            // Scanner les classes avec @Controller
            List<String> controllers = Utils.getClassThatHasThisAnnotation(
                basePackage, 
                realPath, 
                mg.itu.annotation.Controller.class
            );
            
            System.out.println("Controllers trouvés: " + controllers);
            
            // Stocker la liste dans le contexte de l'application
            context.setAttribute("listController", controllers);
            
            System.out.println("=== ControllerListener: Scan terminé ===");
            
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Erreur lors du scan des controllers: " + e.getMessage());
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("=== ControllerListener: Arrêt de l'application ===");
    }
}
