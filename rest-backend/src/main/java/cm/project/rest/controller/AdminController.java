package cm.project.rest.controller;

import cm.project.rest.dto.ApiResponse;
import cm.project.rest.dto.UserResponse;
import cm.project.rest.entity.User;
import cm.project.rest.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

// d:/Bureau/Dev-ing-service/rest-backend/src/main/java/cm/project/rest/controller/AdminController.java

/**
 * Contrôleur réservé aux administrateurs pour la gestion des utilisateurs.
 * Protégé par la règle .requestMatchers("/api/admin/**").hasRole("ADMIN") dans SecurityConfig.
 */
@RestController
@RequestMapping("/api/admin/users")
public class AdminController {

    private final UserService userService;

    public AdminController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAllUsers() {
        List<UserResponse> users = userService.getAllUsers().stream()
                .map(UserResponse::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(ApiResponse.success("Liste des utilisateurs récupérée.", users));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> getUser(@PathVariable UUID id) {
        User user = userService.getUserById(id);
        return ResponseEntity.ok(ApiResponse.success("Utilisateur récupéré.", new UserResponse(user)));
    }

    @PutMapping("/{id}/role")
    public ResponseEntity<ApiResponse<Void>> updateUserRole(
            @PathVariable UUID id,
            @RequestParam String role) {
        userService.updateUserRole(id, role);
        return ResponseEntity.ok(ApiResponse.success("Rôle mis à jour avec succès.", null));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteUser(@PathVariable UUID id) {
        userService.deleteUser(id);
        return ResponseEntity.ok(ApiResponse.success("Utilisateur supprimé.", null));
    }
}
