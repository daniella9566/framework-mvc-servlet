package mg.itu.util;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebListener;
import java.util.Map;
import mg.itu.mapping.Mapping;
import mg.itu.util.UrlMethod;

@WebListener
public class DemmarageListener implements ServletContextListener {
    
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ServletContext context = sce.getServletContext();
        
        try {
            System.out.println("=== DemmarageListener: Initialisation au démarrage ===");
            
            String basePackage = context.getInitParameter("controllerPackage");
            String path = basePackage.replace('.', '/');
            String realPath = context.getRealPath("/WEB-INF/classes/" + path);
            
            System.out.println("Package à scanner: " + basePackage);
            System.out.println("Chemin réel: " + realPath);
            
            // Scanner les controllers
            ControllerScanner scanner = new ControllerScanner(basePackage, realPath);
            Map<UrlMethod, Mapping> urlMappings = scanner.getUrlMappings();
            
            // Stocker les mappings dans le ServletContext
            context.setAttribute("urlMappings", urlMappings);
            
            System.out.println("Mappings chargés et stockés: " + urlMappings.keySet());
            System.out.println("=== DemmarageListener: Initialisation terminée ===");
            
        } catch (Exception e) {
            System.err.println("Erreur lors de l'initialisation: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("=== DemmarageListener: Arrêt de l'application ===");
    }
}
