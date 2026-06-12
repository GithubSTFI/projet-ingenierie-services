package cm.project.soap.dto;

import cm.project.soap.entity.Resource;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;

// d:/Bureau/Dev-ing-service/soap-backend/src/main/java/cm/project/soap/dto/ResourceDto.java

@XmlRootElement(name = "Resource")
@XmlAccessorType(XmlAccessType.FIELD)
public class ResourceDto {
    private String id;
    private String title;
    private String description;
    private String fileUrl;
    private String ownerUsername;
    private String createdAt;

    public ResourceDto() {}

    public ResourceDto(Resource resource) {
        this.id = resource.getId() != null ? resource.getId().toString() : null;
        this.title = resource.getTitle();
        this.description = resource.getDescription();
        this.fileUrl = resource.getFileUrl();
        this.ownerUsername = resource.getOwner() != null ? resource.getOwner().getUsername() : null;
        this.createdAt = resource.getCreatedAt() != null ? resource.getCreatedAt().toString() : null;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getFileUrl() { return fileUrl; }
    public void setFileUrl(String fileUrl) { this.fileUrl = fileUrl; }

    public String getOwnerUsername() { return ownerUsername; }
    public void setOwnerUsername(String ownerUsername) { this.ownerUsername = ownerUsername; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
}
