package mg.itu.controller;

import mg.itu.annotation.Controller;
import mg.itu.annotation.UrlMapping;
import mg.itu.annotation.ResponseBody;
import mg.itu.annotation.Auth;
import mg.itu.annotation.Formulaire;
import mg.itu.view.Model;
import mg.itu.view.ModelAndView;
import mg.itu.session.MySession;
import mg.itu.model.User;
import jakarta.servlet.http.HttpSession;

@Controller
public class TestController {
    
    @UrlMapping(value = "/", method = "GET")
    public ModelAndView index(Model model) {
        model.addAttribute("message", "Bienvenue dans le framework Spring custom (Sprint11)!");
        return new ModelAndView("index");
    }
    
    @UrlMapping(value = "/login", method = "GET")
    public ModelAndView loginForm(Model model) {
        return new ModelAndView("login");
    }
    
    @UrlMapping(value = "/login", method = "POST")
    @Formulaire
    public ModelAndView login(String username, String rolesStr, HttpSession session, Model model) {
        String[] roles;
        if (rolesStr != null && !rolesStr.trim().isEmpty()) {
            roles = rolesStr.split(",");
            // Nettoyer les espaces
            for (int i = 0; i < roles.length; i++) {
                roles[i] = roles[i].trim();
            }
        } else {
            roles = new String[]{"user"}; // rôle par défaut
        }
        
        User user = new User(username, roles);
        session.setAttribute("user", username);
        session.setAttribute("currentUser", user);
        model.addAttribute("message", "Connexion réussie!");
        model.addAttribute("username", username);
        model.addAttribute("roles", String.join(", ", roles));
        return new ModelAndView("loginSuccess");
    }
    
    @UrlMapping(value = "/logout", method = "GET")
    public ModelAndView logout(HttpSession session, Model model) {
        session.removeAttribute("user");
        session.removeAttribute("currentUser");
        model.addAttribute("message", "Déconnexion réussie!");
        return new ModelAndView("loginSuccess");
    }
    
    @UrlMapping(value = "/protected", method = "GET")
    @Auth
    public ModelAndView protectedPage(User user, Model model) {
        model.addAttribute("username", user.getUsername());
        return new ModelAndView("protected");
    }
    
    @UrlMapping(value = "/admin", method = "GET")
    @Auth(role = {"admin"})
    public ModelAndView adminPage(User user, Model model) {
        model.addAttribute("username", user.getUsername());
        model.addAttribute("roles", String.join(", ", user.getRoles()));
        return new ModelAndView("admin");
    }
    
    @UrlMapping(value = "/manager", method = "GET")
    @Auth(role = {"admin", "manager"})
    public ModelAndView managerPage(User user, Model model) {
        model.addAttribute("username", user.getUsername());
        model.addAttribute("roles", String.join(", ", user.getRoles()));
        return new ModelAndView("manager");
    }
    
    @UrlMapping(value = "/api/user", method = "GET")
    @Auth
    @ResponseBody
    public User getUserApi(User user) {
        return user;
    }
}
