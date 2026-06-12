package cm.project.rest.dto;

import jakarta.validation.constraints.NotBlank;

// d:/Bureau/Dev-ing-service/rest-backend/src/main/java/cm/project/rest/dto/LoginRequest.java

/**
 * DTO pour la requête de connexion.
 */
public class LoginRequest {

    @NotBlank(message = "Le nom d'utilisateur est obligatoire")
    private String username;

    @NotBlank(message = "Le mot de passe est obligatoire")
    private String password;

    // --- Constructeurs ---
    public LoginRequest() {}
    public LoginRequest(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // --- Getters & Setters ---
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
