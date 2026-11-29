package mg.itu.util;

import java.io.File;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import mg.itu.annotation.Controller;
import mg.itu.annotation.UrlMapping;
import mg.itu.mapping.Mapping;

public class ControllerScanner {

    private List<String> listController = new ArrayList<>();
    private Map<UrlMethod, Mapping> urlMappings = new HashMap<>();

    public ControllerScanner(String basePackage, String realPath) {
        if (basePackage == null || basePackage.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Le parametre 'controllerPackage' est absent ou vide dans web.xml");
        }
        File dir = (realPath == null) ? null : new File(realPath);
        if (dir == null || !dir.isDirectory()) {
            throw new IllegalArgumentException(
                    "Package de controllers introuvable : " + basePackage + " (" + realPath + ")");
        }
        try {
            scanner(dir, basePackage);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Classe introuvable pendant le scan : " + e.getMessage(), e);
        }
    }

    /** Parcourt le dossier (et ses sous-packages) a la recherche des @Controller. */
    private void scanner(File dir, String pkg) throws ClassNotFoundException {
        File[] fichiers = dir.listFiles();
        if (fichiers == null) {
            return;
        }
        for (File f : fichiers) {
            if (f.isDirectory()) {
                scanner(f, pkg + "." + f.getName());
            } else if (f.getName().endsWith(".class") && !f.getName().contains("$")) {
                String className = pkg + "." + f.getName().replace(".class", "");
                enregistrer(Class.forName(className));
            }
        }
    }

    private void enregistrer(Class<?> clazz) {
        if (!clazz.isAnnotationPresent(Controller.class)) {
            return;
        }
        listController.add(clazz.getName());

        for (Method m : clazz.getDeclaredMethods()) {
            if (!m.isAnnotationPresent(UrlMapping.class)) {
                continue;
            }
            UrlMapping annotation = m.getAnnotation(UrlMapping.class);
            UrlMethod urlMethod = new UrlMethod(annotation.value(), annotation.method());

            if (urlMappings.containsKey(urlMethod)) {
                throw new IllegalStateException("URL deja declaree : " + urlMethod);
            }
            urlMappings.put(urlMethod, new Mapping(clazz, m));
        }
    }

    public List<String> getListController() {
        return listController;
    }

    public Map<UrlMethod, Mapping> getUrlMappings() {
        return urlMappings;
    }
}
