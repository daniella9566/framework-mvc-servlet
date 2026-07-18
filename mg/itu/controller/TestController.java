package mg.itu.controller;

import mg.itu.annotation.Controller;
import mg.itu.annotation.UrlMapping;
import mg.itu.view.Model;
import mg.itu.view.ModelAndView;
import java.util.ArrayList;
import java.util.List;

@Controller
public class TestController {
    
    @UrlMapping(value = "/list", method = "GET")
    public ModelAndView list(Model model) {
        // Créer des données statiques
        List<String> items = new ArrayList<>();
        items.add("Item 1");
        items.add("Item 2");
        items.add("Item 3");
        
        // Ajouter les données au Model
        model.addAttribute("items", items);
        model.addAttribute("title", "Liste des items");
        
        // Retourner ModelAndView avec le nom de la vue
        return new ModelAndView("list");
    }
    
    @UrlMapping(value = "/", method = "GET")
    public ModelAndView index(Model model) {
        model.addAttribute("message", "Bienvenue dans le framework Spring custom (Sprint5Bis)!");
        return new ModelAndView("index");
    }
}
