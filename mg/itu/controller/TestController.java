package mg.itu.controller;

import java.util.LinkedHashMap;
import java.util.Map;

import mg.itu.annotation.Controller;
import mg.itu.annotation.UrlMapping;
import mg.itu.annotation.ResponseBody;
import mg.itu.annotation.Auth;
import mg.itu.view.Model;
import mg.itu.view.ModelAndView;
import mg.itu.session.MySession;

@Controller
public class TestController {
    
    @UrlMapping(value = "/", method = "GET")
    public ModelAndView index(Model model) {
        model.addAttribute("message", "Bienvenue dans le framework Spring custom (Sprint10Bis)!");
        return new ModelAndView("index");
    }
    
    @UrlMapping(value = "/login", method = "GET")
    public ModelAndView loginForm(Model model) {
        return new ModelAndView("login");
    }
    
    @UrlMapping(value = "/login", method = "POST")
    public ModelAndView login(String username, String role, MySession session, Model model) {
        session.ajouter("user", username);
        session.ajouter("role", role);
        model.addAttribute("message", "Connexion réussie!");
        return new ModelAndView("loginSuccess");
    }
    
    @UrlMapping(value = "/logout", method = "GET")
    public ModelAndView logout(MySession session, Model model) {
        session.supprimer("user");
        session.supprimer("role");
        model.addAttribute("message", "Déconnexion réussie!");
        return new ModelAndView("loginSuccess");
    }
    
    @UrlMapping(value = "/protected", method = "GET")
    @Auth
    public ModelAndView protectedPage(MySession session, Model model) {
        String user = (String) session.get("user");
        model.addAttribute("username", user);
        return new ModelAndView("protected");
    }
    
    @UrlMapping(value = "/admin", method = "GET")
    @Auth(role = {"admin"})
    public ModelAndView adminPage(MySession session, Model model) {
        String user = (String) session.get("user");
        String role = (String) session.get("role");
        model.addAttribute("username", user);
        model.addAttribute("role", role);
        return new ModelAndView("admin");
    }
    
    @UrlMapping(value = "/api/protected", method = "GET")
    @Auth
    @ResponseBody
    public Map<String, Object> protectedApi(MySession session) {
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("user", session.get("user"));
        return data;
    }
    
    @UrlMapping(value = "/api/admin", method = "GET")
    @Auth(role = {"admin"})
    @ResponseBody
    public Map<String, Object> adminApi(MySession session) {
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("user", session.get("user"));
        data.put("role", session.get("role"));
        return data;
    }
}
