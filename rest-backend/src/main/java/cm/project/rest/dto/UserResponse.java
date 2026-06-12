package cm.project.rest.dto;

import cm.project.rest.entity.User;

import java.time.LocalDateTime;
import java.util.UUID;

// d:/Bureau/Dev-ing-service/rest-backend/src/main/java/cm/project/rest/dto/UserResponse.java

/**
 * DTO pour envoyer les informations d'un utilisateur (sans exposer le mot de passe).
 */
public class UserResponse {
    private UUID id;
    private String username;
    private String email;
    private String role;
    private LocalDateTime createdAt;

    // --- Constructeurs ---
    public UserResponse() {}

    public UserResponse(User user) {
        this.id = user.getId();
        this.username = user.getUsername();
        this.email = user.getEmail();
        this.role = user.getRole();
        this.createdAt = user.getCreatedAt();
    }

    // --- Getters & Setters ---
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
