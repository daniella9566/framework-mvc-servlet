package mg.itu.model;

/**
 * Classe User pour la gestion de l'authentification et des rôles
 * Contient un tableau de rôles (String[]) pour gérer les autorisations
 */
public class User {
    
    private String username;
    private String[] roles;
    
    public User() {
    }
    
    public User(String username, String[] roles) {
        this.username = username;
        this.roles = roles;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String[] getRoles() {
        return roles;
    }
    
    public void setRoles(String[] roles) {
        this.roles = roles;
    }
    
    /**
     * Vérifie si l'utilisateur a un rôle spécifique
     */
    public boolean hasRole(String role) {
        if (roles == null) {
            return false;
        }
        for (String r : roles) {
            if (role.equals(r)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Vérifie si l'utilisateur a au moins un des rôles spécifiés
     */
    public boolean hasAnyRole(String[] requiredRoles) {
        if (roles == null || requiredRoles == null) {
            return false;
        }
        for (String required : requiredRoles) {
            if (hasRole(required)) {
                return true;
            }
        }
        return false;
    }
}
