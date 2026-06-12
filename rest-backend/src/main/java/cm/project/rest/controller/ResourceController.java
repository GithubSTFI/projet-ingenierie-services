package cm.project.rest.controller;

import cm.project.rest.dto.ApiResponse;
import cm.project.rest.dto.ResourceRequest;
import cm.project.rest.dto.ResourceResponse;
import cm.project.rest.service.FileService;
import cm.project.rest.service.ResourceService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.List;
import java.util.UUID;

// d:/Bureau/Dev-ing-service/rest-backend/src/main/java/cm/project/rest/controller/ResourceController.java

/**
 * Contrôleur gérant le CRUD des ressources métier.
 */
@RestController
@RequestMapping("/api/resources")
public class ResourceController {

    private final ResourceService resourceService;
    private final FileService fileService;

    public ResourceController(ResourceService resourceService, FileService fileService) {
        this.resourceService = resourceService;
        this.fileService = fileService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ResourceResponse>> createResource(
            @Valid @RequestBody ResourceRequest request, Authentication authentication) {
        ResourceResponse response = resourceService.createResource(request, authentication.getName());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Ressource créée avec succès.", response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ResourceResponse>>> getAllResources(Authentication authentication) {
        String role = getRoleFromAuthentication(authentication);
        List<ResourceResponse> responses = resourceService.getAllResources(authentication.getName(), role);
        return ResponseEntity.ok(ApiResponse.success("Ressources récupérées avec succès.", responses));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ResourceResponse>> getResource(
            @PathVariable UUID id, Authentication authentication) {
        String role = getRoleFromAuthentication(authentication);
        ResourceResponse response = resourceService.getResource(id, authentication.getName(), role);
        return ResponseEntity.ok(ApiResponse.success("Ressource récupérée avec succès.", response));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ResourceResponse>> updateResource(
            @PathVariable UUID id, @Valid @RequestBody ResourceRequest request, Authentication authentication) {
        String role = getRoleFromAuthentication(authentication);
        ResourceResponse response = resourceService.updateResource(id, request, authentication.getName(), role);
        return ResponseEntity.ok(ApiResponse.success("Ressource mise à jour avec succès.", response));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteResource(
            @PathVariable UUID id, Authentication authentication) {
        String role = getRoleFromAuthentication(authentication);
        resourceService.deleteResource(id, authentication.getName(), role);
        return ResponseEntity.ok(ApiResponse.success("Ressource supprimée avec succès.", null));
    }

    @PostMapping("/{id}/upload")
    public ResponseEntity<ApiResponse<ResourceResponse>> uploadFile(
            @PathVariable UUID id,
            @RequestParam("file") MultipartFile file,
            Authentication authentication) {

        String role = getRoleFromAuthentication(authentication);

        // Vérifier que l'utilisateur a accès à cette ressource avant l'upload
        resourceService.getResource(id, authentication.getName(), role);

        // Stocker le fichier physiquement et récupérer son nom unique
        String fileName = fileService.storeFile(file);

        // Générer l'URL publique de téléchargement
        String fileDownloadUri = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/api/files/")
                .path(fileName)
                .toUriString();

        // Mettre à jour la ressource avec l'URL du fichier
        ResourceResponse response = resourceService.attachFileToResource(id, fileDownloadUri, authentication.getName(), role);

        return ResponseEntity.ok(ApiResponse.success("Fichier uploadé et rattaché avec succès.", response));
    }

    // Méthode utilitaire pour extraire le rôle depuis l'objet Authentication
    private String getRoleFromAuthentication(Authentication authentication) {
        return authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .findFirst()
                .orElse("ROLE_USER");
    }
}
