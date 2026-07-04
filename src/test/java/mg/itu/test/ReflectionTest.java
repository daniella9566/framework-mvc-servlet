package mg.itu.test;

import java.lang.reflect.Method;

public class ReflectionTest {
    
    public static void main(String[] args) {
        System.out.println("=== Test Reflection pour appeler méthode controller ===");
        
        try {
            // Charger la classe TestController
            Class<?> controllerClass = Class.forName("mg.itu.controller.TestController");
            
            // Créer une instance
            Object controllerInstance = controllerClass.getDeclaredConstructor().newInstance();
            
            // Récupérer la méthode testGet
            Method testGetMethod = controllerClass.getDeclaredMethod("testGet");
            System.out.println("Méthode trouvée: " + testGetMethod.getName());
            
            // Récupérer la méthode testPost
            Method testPostMethod = controllerClass.getDeclaredMethod("testPost");
            System.out.println("Méthode trouvée: " + testPostMethod.getName());
            
            // Appeler les méthodes par réflexion
            System.out.println("\nAppel de testGet() par réflexion:");
            testGetMethod.invoke(controllerInstance);
            
            System.out.println("\nAppel de testPost() par réflexion:");
            testPostMethod.invoke(controllerInstance);
            
            System.out.println("\n=== Test Reflection terminé avec succès ===");
            
        } catch (Exception e) {
            System.err.println("Erreur lors du test de réflexion: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
