package mg.itu.test;

import mg.itu.annotation.Controller;
import mg.itu.annotation.UrlMapping;

@Controller
public class TestController {
    
    @UrlMapping("/")
    public void index() {
        System.out.println("TestController - index called");
    }
    
    @UrlMapping("/test")
    public void testMethod() {
        System.out.println("TestController - testMethod called");
    }
}
