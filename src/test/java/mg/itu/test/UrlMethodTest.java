package mg.itu.test;

import mg.itu.util.UrlMethod;
import mg.itu.mapping.Mapping;
import java.util.HashMap;
import java.util.Map;

public class UrlMethodTest {
    
    public static void main(String[] args) {
        System.out.println("=== Test UrlMethod equals() and hashCode() ===");
        
        // Create UrlMethod instances
        UrlMethod u1 = new UrlMethod("/test", "GET");
        UrlMethod u2 = new UrlMethod("/test", "POST");
        UrlMethod u3 = new UrlMethod("/test", "GET");
        
        // Test equals
        System.out.println("u1.equals(u2) (same URL, different method): " + u1.equals(u2));
        System.out.println("u1.equals(u3) (same URL, same method): " + u1.equals(u3));
        System.out.println("u1.equals(u1) (same instance): " + u1.equals(u1));
        
        // Test hashCode
        System.out.println("u1.hashCode(): " + u1.hashCode());
        System.out.println("u2.hashCode(): " + u2.hashCode());
        System.out.println("u3.hashCode(): " + u3.hashCode());
        
        // Test in Map
        Map<UrlMethod, Mapping> map = new HashMap<>();
        map.put(u1, new Mapping("TestController", "testGet"));
        
        System.out.println("\n=== Test Map with UrlMethod key ===");
        System.out.println("Map size after adding u1: " + map.size());
        
        // Try to add u3 (should not increase size because equals returns true)
        map.put(u3, new Mapping("TestController", "testGet2"));
        System.out.println("Map size after adding u3 (same as u1): " + map.size());
        
        // Try to add u2 (should increase size because equals returns false)
        map.put(u2, new Mapping("TestController", "testPost"));
        System.out.println("Map size after adding u2 (different method): " + map.size());
        
        // Test containsKey
        System.out.println("\nmap.containsKey(u1): " + map.containsKey(u1));
        System.out.println("map.containsKey(u2): " + map.containsKey(u2));
        System.out.println("map.containsKey(u3): " + map.containsKey(u3));
        
        // Test duplicate detection
        System.out.println("\n=== Test Duplicate Detection ===");
        UrlMethod u4 = new UrlMethod("/test", "GET");
        if (map.containsKey(u4)) {
            System.out.println("ERROR: /test with GET already exists in map!");
        } else {
            System.out.println("OK: /test with GET can be added");
        }
    }
}
