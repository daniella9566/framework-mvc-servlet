package mg.itu.listener;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import mg.itu.util.ControllerScanner;
import java.util.Map;
import mg.itu.util.UrlMethod;
import mg.itu.mapping.Mapping;

@WebListener
public class ApplicationListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ServletContext servletContext = sce.getServletContext();

        try {
            // Scanner les controllers et stocker les mappings dans le ServletContext
            String basePackage = servletContext.getInitParameter("controllerPackage");
            String path = basePackage.replace('.', '/');
            String realPath = servletContext.getRealPath("/WEB-INF/classes/" + path);
            
            System.out.println("=== ApplicationListener: Scan des controllers ===");
            System.out.println("Package: " + basePackage);
            System.out.println("Chemin: " + realPath);
            
            ControllerScanner scanner = new ControllerScanner(basePackage, realPath);
            Map<UrlMethod, Mapping> urlMappings = scanner.getUrlMappings();
            
            servletContext.setAttribute("urlMappings", urlMappings);
            
            System.out.println("Mappings chargés: " + urlMappings.keySet());
            System.out.println("=== ApplicationListener: Scan terminé ===");

            // Détecter Spring si présent
            try {
                Class<?> utils = Class.forName(
                        "org.springframework.web.context.support.WebApplicationContextUtils");

                Object springContext = utils
                        .getMethod("getWebApplicationContext", ServletContext.class)
                        .invoke(null, servletContext);

                servletContext.setAttribute("springContext", springContext);
                servletContext.log("## Spring detecte et recupere avec succes ##");

            } catch (Exception e) {
                servletContext.log("## Spring non detecte (appli sans base de donnees ?) : " + e.getMessage() + " ##");
            }

        } catch (Exception e) {
            System.err.println("Erreur lors de l'initialisation: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        sce.getServletContext().log("## Arret de l'application ##");
    }
}
