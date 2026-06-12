package cm.project.rest.dto;

// d:/Bureau/Dev-ing-service/rest-backend/src/main/java/cm/project/rest/dto/LoginResponse.java

/**
 * DTO pour la réponse de connexion (renvoie le token JWT et les infos utilisateur).
 */
public class LoginResponse {
    private String token;
    private String type = "Bearer";
    private String username;
    private String email;
    private String role;

    // --- Constructeurs ---
    public LoginResponse() {}

    public LoginResponse(String token, String username, String email, String role) {
        this.token = token;
        this.username = username;
        this.email = email;
        this.role = role;
    }

    // --- Getters & Setters ---
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
