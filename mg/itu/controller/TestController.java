package mg.itu.controller;

import java.util.LinkedHashMap;
import java.util.Map;

import mg.itu.annotation.Controller;
import mg.itu.annotation.UrlMapping;
import mg.itu.annotation.ResponseBody;
import mg.itu.annotation.Formulaire;
import mg.itu.view.Model;
import mg.itu.view.ModelAndView;
import jakarta.servlet.http.HttpSession;

@Controller
public class TestController {
    
    @UrlMapping(value = "/", method = "GET")
    public ModelAndView index(Model model) {
        model.addAttribute("message", "Bienvenue dans le framework Spring custom (Sprint7)!");
        return new ModelAndView("index");
    }
    
    @UrlMapping(value = "/form", method = "GET")
    public ModelAndView showForm(Model model) {
        return new ModelAndView("form");
    }
    
    @UrlMapping(value = "/save", method = "POST")
    @Formulaire
    public ModelAndView savePerson(String nom, Integer age, Model model) {
        model.addAttribute("savedName", nom);
        model.addAttribute("savedAge", age);
        model.addAttribute("message", "Données sauvegardées avec succès!");
        return new ModelAndView("result");
    }
    
    @UrlMapping(value = "/session", method = "GET")
    public ModelAndView sessionTest(HttpSession session, Model model) {
        Integer count = (Integer) session.getAttribute("visitCount");
        if (count == null) {
            count = 0;
        }
        count++;
        session.setAttribute("visitCount", count);
        model.addAttribute("visitCount", count);
        return new ModelAndView("session");
    }
    
    @UrlMapping(value = "/api/person", method = "POST")
    @ResponseBody
    public Map<String, Object> savePersonApi(String nom, Integer age) {
        Map<String, Object> person = new LinkedHashMap<>();
        person.put("nom", nom);
        person.put("age", age);
        return person;
    }
}
