package mg.itu.controller;

import mg.itu.annotation.Controller;
import mg.itu.annotation.UrlMapping;
import mg.itu.annotation.ResponseBody;
import mg.itu.annotation.Formulaire;
import mg.itu.view.Model;
import mg.itu.view.ModelAndView;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Controller
public class TestController {
    
    @UrlMapping(value = "/", method = "GET")
    public ModelAndView index(Model model) {
        model.addAttribute("message", "Bienvenue dans le framework Spring custom (Sprint7Bis)!");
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
    
    @UrlMapping(value = "/saveObject", method = "POST")
    @Formulaire
    public ModelAndView saveObject(Person person, Model model) {
        model.addAttribute("person", person);
        model.addAttribute("message", "Objet sauvegardé avec succès!");
        return new ModelAndView("resultObject");
    }
    
    @UrlMapping(value = "/upload", method = "GET")
    public ModelAndView showUploadForm(Model model) {
        return new ModelAndView("upload");
    }
    
    @UrlMapping(value = "/upload", method = "POST")
    @Formulaire
    public ModelAndView uploadFile(Part file, Model model) {
        String fileName = null;
        if (file != null && file.getSize() > 0) {
            fileName = file.getSubmittedFileName();
            try (InputStream input = file.getInputStream()) {
                Path uploadPath = Paths.get(System.getProperty("java.io.tmpdir"), "framework-uploads");
                if (!Files.exists(uploadPath)) {
                    Files.createDirectories(uploadPath);
                }
                Path filePath = uploadPath.resolve(fileName);
                Files.copy(input, filePath, StandardCopyOption.REPLACE_EXISTING);
                model.addAttribute("fileName", fileName);
                model.addAttribute("fileSize", file.getSize());
                model.addAttribute("message", "Fichier uploadé avec succès!");
            } catch (IOException e) {
                model.addAttribute("error", "Erreur lors de l'upload: " + e.getMessage());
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
    
    @UrlMapping(value = "/api/person", method = "POST")
    @ResponseBody
    public Person savePersonApi(String nom, Integer age) {
        return new Person(nom, age);
    }
    
    // Classe POJO pour le binding d'objet
    public static class Person {
        private String nom;
        private Integer age;
        
        public Person() {}
        
        public Person(String nom, Integer age) {
            this.nom = nom;
            this.age = age;
        }
        
        public String getNom() {
            return nom;
        }
        
        public void setNom(String nom) {
            this.nom = nom;
        }
        
        public Integer getAge() {
            return age;
        }
        
        public void setAge(Integer age) {
            this.age = age;
        }
    }
}
