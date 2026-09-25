package mg.itu.controller;

import mg.itu.annotation.Controller;
import mg.itu.annotation.UrlMapping;
import mg.itu.annotation.ResponseBody;
import mg.itu.view.Model;
import mg.itu.view.ModelAndView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class TestController {
    
    @UrlMapping(value = "/api/list", method = "GET")
    @ResponseBody
    public List<String> getListJson() {
        List<String> items = new ArrayList<>();
        items.add("Item 1");
        items.add("Item 2");
        items.add("Item 3");
        return items;
    }
    
    @UrlMapping(value = "/api/map", method = "GET")
    @ResponseBody
    public Map<String, Object> getMapJson() {
        Map<String, Object> data = new HashMap<>();
        data.put("name", "Test");
        data.put("value", 42);
        data.put("active", true);
        return data;
    }
    
    @UrlMapping(value = "/api/object", method = "GET")
    @ResponseBody
    public Person getPersonJson() {
        return new Person("John Doe", 30);
    }
    
    @UrlMapping(value = "/list", method = "GET")
    public ModelAndView list(Model model) {
        List<String> items = new ArrayList<>();
        items.add("Item 1");
        items.add("Item 2");
        items.add("Item 3");
        
        model.addAttribute("items", items);
        model.addAttribute("title", "Liste des items");
        
        return new ModelAndView("list");
    }
    
    @UrlMapping(value = "/", method = "GET")
    public ModelAndView index(Model model) {
        model.addAttribute("message", "Bienvenue dans le framework Spring custom (Sprint6)!");
        return new ModelAndView("index");
    }
    
    // Classe interne pour tester la sérialisation JSON d'objets
    public static class Person {
        private String name;
        private int age;
        
        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }
        
        public String getName() {
            return name;
        }
        
        public int getAge() {
            return age;
        }
    }
}
