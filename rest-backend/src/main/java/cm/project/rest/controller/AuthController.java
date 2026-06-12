package cm.project.rest.controller;

import cm.project.rest.dto.ApiResponse;
import cm.project.rest.dto.LoginRequest;
import cm.project.rest.dto.LoginResponse;
import cm.project.rest.dto.RegisterRequest;
import cm.project.rest.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// d:/Bureau/Dev-ing-service/rest-backend/src/main/java/cm/project/rest/controller/AuthController.java

/**
 * Contrôleur gérant l'authentification et l'inscription des utilisateurs.
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<Void>> register(@Valid @RequestBody RegisterRequest request) {
        authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Utilisateur inscrit avec succès.", null));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@Valid @RequestBody LoginRequest request) {
        LoginResponse response = authService.login(request);
        return ResponseEntity.ok(ApiResponse.success("Connexion réussie.", response));
    }
}
