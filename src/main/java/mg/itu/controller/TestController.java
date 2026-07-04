package mg.itu.controller;

import mg.itu.annotation.Controller;
import mg.itu.annotation.UrlMapping;

@Controller
public class TestController {
    
    @UrlMapping(value = "/test", method = "GET")
    public void testGet() {
        System.out.println("TestController - testGet() called via GET");
    }
    
    @UrlMapping(value = "/test", method = "POST")
    public void testPost() {
        System.out.println("TestController - testPost() called via POST");
    }
}
