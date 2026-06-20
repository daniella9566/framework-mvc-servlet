package mg.itu.util;

import java.io.*;
import java.util.*;

public class Utils {

    /**
     * Parcourt un package et retourne la liste de toutes les classes
     * @param packageName Le nom du package à parcourir
     * @param realPath Le chemin réel du package dans le système de fichiers
     * @return Liste des noms de classes complets
     */
    public static List<String> getListClass(String packageName, String realPath) {
        List<String> classes = new ArrayList<>();
        
        try {
            File dir = new File(realPath);
            
            if (dir.exists() && dir.isDirectory()) {
                parcourirPackage(dir, packageName, classes);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return classes;
    }

    /**
     * Méthode récursive pour parcourir un package
     */
    private static void parcourirPackage(File dir, String packageName, List<String> classes) {
        File[] files = dir.listFiles();
        
        if (files != null) {
            for (File file : files) {
                if (file.isDirectory()) {
                    parcourirPackage(file, packageName + "." + file.getName(), classes);
                } else if (file.getName().endsWith(".class")) {
                    String className = packageName + "." + file.getName().replace(".class", "");
                    classes.add(className);
                }
            }
        }
    }

    /**
     * Retourne les classes qui ont une annotation spécifique
     * @param packageName Le nom du package
     * @param realPath Le chemin réel du package
     * @param annotationClass L'annotation à rechercher
     * @return Liste des classes avec l'annotation
     */
    public static List<String> getClassThatHasThisAnnotation(String packageName, String realPath, Class<?> annotationClass) {
        List<String> annotatedClasses = new ArrayList<>();
        List<String> allClasses = getListClass(packageName, realPath);
        
        for (String className : allClasses) {
            try {
                Class<?> clazz = Class.forName(className);
                if (annotationExist(clazz, annotationClass)) {
                    annotatedClasses.add(className);
                }
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
        
        return annotatedClasses;
    }

    /**
     * Retourne les méthodes qui ont une annotation spécifique
     * @param packageName Le nom du package
     * @param realPath Le chemin réel du package
     * @param annotationClass L'annotation à rechercher
     * @return Map className -> List of method names with annotation
     */
    public static Map<String, List<String>> getMethodsThatHasThisAnnotation(String packageName, String realPath, Class<?> annotationClass) {
        Map<String, List<String>> annotatedMethods = new HashMap<>();
        List<String> allClasses = getListClass(packageName, realPath);
        
        for (String className : allClasses) {
            try {
                Class<?> clazz = Class.forName(className);
                List<String> methodsWithAnnotation = new ArrayList<>();
                
                for (java.lang.reflect.Method method : clazz.getDeclaredMethods()) {
                    if (method.isAnnotationPresent(annotationClass.asSubclass(java.lang.annotation.Annotation.class))) {
                        methodsWithAnnotation.add(method.getName());
                    }
                }
                
                if (!methodsWithAnnotation.isEmpty()) {
                    annotatedMethods.put(className, methodsWithAnnotation);
                }
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
        
        return annotatedMethods;
    }

    /**
     * Vérifie si une annotation existe sur une classe
     * @param clazz La classe à vérifier
     * @param annotationClass L'annotation à rechercher
     * @return true si l'annotation est présente
     */
    public static boolean annotationExist(Class<?> clazz, Class<?> annotationClass) {
        return clazz.isAnnotationPresent(annotationClass.asSubclass(java.lang.annotation.Annotation.class));
    }

    /**
     * Vérifie si une annotation existe sur une méthode
     * @param method La méthode à vérifier
     * @param annotationClass L'annotation à rechercher
     * @return true si l'annotation est présente
     */
    public static boolean annotationExist(java.lang.reflect.Method method, Class<?> annotationClass) {
        return method.isAnnotationPresent(annotationClass.asSubclass(java.lang.annotation.Annotation.class));
    }

    /**
     * Vérifie si une annotation existe sur un champ
     * @param field Le champ à vérifier
     * @param annotationClass L'annotation à rechercher
     * @return true si l'annotation est présente
     */
    public static boolean annotationExist(java.lang.reflect.Field field, Class<?> annotationClass) {
        return field.isAnnotationPresent(annotationClass.asSubclass(java.lang.annotation.Annotation.class));
    }
}
