package mg.itu.controller;

import mg.itu.annotation.Controller;
import mg.itu.annotation.UrlMapping;
import mg.itu.annotation.ResponseBody;
import mg.itu.annotation.Formulaire;
import mg.itu.view.Model;
import mg.itu.view.ModelAndView;
import mg.itu.upload.MapFile;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@Controller
public class TestController {
    
    @UrlMapping(value = "/", method = "GET")
    public ModelAndView index(Model model) {
        model.addAttribute("message", "Bienvenue dans le framework Spring custom (Sprint8)!");
        return new ModelAndView("index");
    }
    
    @UrlMapping(value = "/upload", method = "GET")
    public ModelAndView showUploadForm(Model model) {
        return new ModelAndView("upload");
    }
    
    @UrlMapping(value = "/upload", method = "POST")
    @Formulaire
    public ModelAndView uploadFile(MapFile file, Model model) {
        if (file != null) {
            model.addAttribute("fileName", file.getFilename());
            model.addAttribute("extension", file.getExtension());
            model.addAttribute("fileSize", file.getSize());
            model.addAttribute("message", "Fichier uploadé avec succès!");
            
            // Optionnel: sauvegarder sur disque
            try {
                String uploadPath = System.getProperty("java.io.tmpdir") + "/framework-uploads";
                String savedPath = file.saveTo(uploadPath);
                model.addAttribute("savedPath", savedPath);
            } catch (IOException e) {
                model.addAttribute("error", "Erreur lors de la sauvegarde: " + e.getMessage());
            }
        } else {
            model.addAttribute("error", "Aucun fichier sélectionné");
        }
        return new ModelAndView("uploadResult");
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
    
    @UrlMapping(value = "/api/file", method = "POST")
    @ResponseBody
    public MapFile uploadFileApi(MapFile file) {
        return file;
    }
}
