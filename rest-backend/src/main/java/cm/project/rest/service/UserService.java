package cm.project.rest.service;

import cm.project.rest.entity.User;

import java.util.List;
import java.util.UUID;

// d:/Bureau/Dev-ing-service/rest-backend/src/main/java/cm/project/rest/service/UserService.java

/**
 * Interface pour la gestion des utilisateurs (réservé aux administrateurs).
 */
public interface UserService {
    List<User> getAllUsers();
    User getUserById(UUID id);
    void updateUserRole(UUID id, String newRole);
    void deleteUser(UUID id);
}
