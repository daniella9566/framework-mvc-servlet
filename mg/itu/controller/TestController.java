package mg.itu.controller;

import mg.itu.annotation.Controller;
import mg.itu.annotation.UrlMapping;
import mg.itu.annotation.ResponseBody;
import mg.itu.annotation.Formulaire;
import mg.itu.view.Model;
import mg.itu.view.ModelAndView;
import mg.itu.session.MySession;
import mg.itu.upload.UploadedFile;

@Controller
public class TestController {
    
    @UrlMapping(value = "/", method = "GET")
    public ModelAndView index(Model model) {
        model.addAttribute("message", "Bienvenue dans le framework Spring custom (Sprint9)!");
        return new ModelAndView("index");
    }
    
    @UrlMapping(value = "/session", method = "GET")
    public ModelAndView sessionTest(MySession session, Model model) {
        Integer count = (Integer) session.get("visitCount");
        if (count == null) {
            count = 0;
        }
        count++;
        session.ajouter("visitCount", count);
        model.addAttribute("visitCount", count);
        return new ModelAndView("session");
    }
    
    @UrlMapping(value = "/setUser", method = "GET")
    public ModelAndView setUser(MySession session, Model model) {
        session.ajouter("username", "JohnDoe");
        session.ajouter("role", "admin");
        model.addAttribute("message", "Utilisateur défini dans la session");
        return new ModelAndView("sessionInfo");
    }
    
    @UrlMapping(value = "/getUser", method = "GET")
    public ModelAndView getUser(MySession session, Model model) {
        model.addAttribute("username", session.get("username"));
        model.addAttribute("role", session.get("role"));
        return new ModelAndView("sessionInfo");
    }
    
    @UrlMapping(value = "/clearSession", method = "GET")
    public ModelAndView clearSession(MySession session, Model model) {
        session.supprimer("username");
        session.supprimer("role");
        model.addAttribute("message", "Session nettoyée");
        return new ModelAndView("sessionInfo");
    }
    
    @UrlMapping(value = "/api/session", method = "GET")
    @ResponseBody
    public MySession getSessionApi(MySession session) {
        return session;
    }
}
