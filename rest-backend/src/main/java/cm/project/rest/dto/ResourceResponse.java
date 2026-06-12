package cm.project.rest.dto;

import cm.project.rest.entity.Resource;

import java.time.LocalDateTime;
import java.util.UUID;

// d:/Bureau/Dev-ing-service/rest-backend/src/main/java/cm/project/rest/dto/ResourceResponse.java

/**
 * DTO pour envoyer les données d'une ressource au client.
 */
public class ResourceResponse {

    private UUID id;
    private String title;
    private String description;
    private String fileUrl;
    private String ownerUsername;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // --- Constructeurs ---
    public ResourceResponse() {}

    /**
     * Constructeur utilitaire permettant de mapper une entité Resource vers ce DTO.
     */
    public ResourceResponse(Resource resource) {
        this.id = resource.getId();
        this.title = resource.getTitle();
        this.description = resource.getDescription();
        this.fileUrl = resource.getFileUrl();
        this.createdAt = resource.getCreatedAt();
        this.updatedAt = resource.getUpdatedAt();
        if (resource.getOwner() != null) {
            this.ownerUsername = resource.getOwner().getUsername();
        }
    }

    // --- Getters & Setters ---
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getFileUrl() { return fileUrl; }
    public void setFileUrl(String fileUrl) { this.fileUrl = fileUrl; }

    public String getOwnerUsername() { return ownerUsername; }
    public void setOwnerUsername(String ownerUsername) { this.ownerUsername = ownerUsername; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
