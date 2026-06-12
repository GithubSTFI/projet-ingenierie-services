package cm.project.rest.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// d:/Bureau/Dev-ing-service/rest-backend/src/main/java/cm/project/rest/dto/ResourceRequest.java

/**
 * DTO pour la création ou la mise à jour d'une ressource.
 */
public class ResourceRequest {

    @NotBlank(message = "Le titre est obligatoire")
    @Size(max = 200, message = "Le titre ne doit pas dépasser 200 caractères")
    private String title;

    private String description;

    // --- Constructeurs ---
    public ResourceRequest() {}
    public ResourceRequest(String title, String description) {
        this.title = title;
        this.description = description;
    }

    // --- Getters & Setters ---
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
