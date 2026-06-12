package cm.project.rest.service;

import cm.project.rest.dto.LoginRequest;
import cm.project.rest.dto.LoginResponse;
import cm.project.rest.dto.RegisterRequest;

// d:/Bureau/Dev-ing-service/rest-backend/src/main/java/cm/project/rest/service/AuthService.java

/**
 * Interface définissant les services d'authentification.
 */
public interface AuthService {
    /**
     * Inscrit un nouvel utilisateur.
     */
    void register(RegisterRequest request);

    /**
     * Authentifie un utilisateur et retourne un JWT.
     */
    LoginResponse login(LoginRequest request);
}
