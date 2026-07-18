package mg.itu.view;

import java.util.HashMap;
import java.util.Map;

/**
 * Classe Model qui encapsule une Map<String, Object>
 * Utilisée comme paramètre dans les méthodes de controller
 * pour passer des données à la vue.
 */
public class Model {
    
    private Map<String, Object> attributes;
    
    public Model() {
        this.attributes = new HashMap<>();
    }
    
    public void addAttribute(String key, Object value) {
        this.attributes.put(key, value);
    }
    
    public Object getAttribute(String key) {
        return this.attributes.get(key);
    }
    
    public Map<String, Object> getAttributes() {
        return this.attributes;
    }
    
    public void setAttributes(Map<String, Object> attributes) {
        this.attributes = attributes;
    }
}
