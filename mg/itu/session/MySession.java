package mg.itu.session;

import java.util.HashMap;
import java.util.Map;

/**
 * Classe MySession pour gérer la session utilisateur
 * Contient une Map<String, Object> pour stocker les données de session
 * Synchronisée avec HttpSession avant et après l'invocation du controller
 */
public class MySession {

    private final Map<String, Object> donnees = new HashMap<>();

    /**
     * Ajoute une variable dans la session
     */
    public void ajouter(String cle, Object valeur) {
        donnees.put(cle, valeur);
    }

    /**
     * Récupère une variable de la session
     */
    public Object get(String cle) {
        return donnees.get(cle);
    }

    /**
     * Supprime une variable de la session
     */
    public void supprimer(String cle) {
        donnees.remove(cle);
    }

    /**
     * Vérifie si une clé existe dans la session
     */
    public boolean contient(String cle) {
        return donnees.containsKey(cle);
    }

    /**
     * Retourne la map complète des données de session
     */
    public Map<String, Object> getDonnees() {
        return donnees;
    }
}
