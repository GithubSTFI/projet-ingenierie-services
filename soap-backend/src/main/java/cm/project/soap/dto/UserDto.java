package cm.project.soap.dto;

import cm.project.soap.entity.User;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;

// d:/Bureau/Dev-ing-service/soap-backend/src/main/java/cm/project/soap/dto/UserDto.java

@XmlRootElement(name = "User")
@XmlAccessorType(XmlAccessType.FIELD)
public class UserDto {
    private String id;
    private String username;
    private String email;
    private String role;
    private String createdAt;

    public UserDto() {}

    public UserDto(User user) {
        this.id = user.getId() != null ? user.getId().toString() : null;
        this.username = user.getUsername();
        this.email = user.getEmail();
        this.role = user.getRole();
        this.createdAt = user.getCreatedAt() != null ? user.getCreatedAt().toString() : null;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
}
