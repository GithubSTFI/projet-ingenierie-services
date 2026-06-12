package cm.project.soap.service.impl;

import cm.project.soap.dto.OperationResponse;
import cm.project.soap.dto.ResourceDto;
import cm.project.soap.entity.Resource;
import cm.project.soap.entity.User;
import cm.project.soap.repository.ResourceRepository;
import cm.project.soap.repository.UserRepository;
import cm.project.soap.service.ResourceWebService;
import jakarta.jws.WebService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

// d:/Bureau/Dev-ing-service/soap-backend/src/main/java/cm/project/soap/service/impl/ResourceWebServiceImpl.java

import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@WebService(endpointInterface = "cm.project.soap.service.ResourceWebService")
public class ResourceWebServiceImpl implements ResourceWebService {

    private final ResourceRepository resourceRepository;
    private final UserRepository userRepository;
    
    @Value("${app.upload.dir}")
    private String uploadDir;

    public ResourceWebServiceImpl(ResourceRepository resourceRepository, UserRepository userRepository) {
        this.resourceRepository = resourceRepository;
        this.userRepository = userRepository;
    }

    private User getCurrentAuthenticatedUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Erreur: Utilisateur non trouvé"));
    }

    private String getCurrentUserRole() {
        return SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream()
                .findFirst()
                .map(auth -> auth.getAuthority())
                .orElse("ROLE_USER");
    }

    @Override
    public ResourceDto createResource(String title, String description) {
        User owner = getCurrentAuthenticatedUser();

        Resource resource = new Resource.Builder()
                .title(title)
                .description(description)
                .owner(owner)
                .build();

        resource = resourceRepository.save(resource);
        return new ResourceDto(resource);
    }

    @Override
    public List<ResourceDto> getAllResources() {
        User user = getCurrentAuthenticatedUser();
        String role = getCurrentUserRole();

        List<Resource> resources;
        if ("ROLE_ADMIN".equals(role)) {
            resources = resourceRepository.findAll();
        } else {
            resources = resourceRepository.findByOwner(user);
        }

        return resources.stream()
                .map(ResourceDto::new)
                .collect(Collectors.toList());
    }

    @Override
    public ResourceDto getResource(String id) {
        Resource resource = resourceRepository.findById(UUID.fromString(id))
                .orElseThrow(() -> new RuntimeException("Erreur: Ressource non trouvée"));

        User user = getCurrentAuthenticatedUser();
        String role = getCurrentUserRole();

        if (!"ROLE_ADMIN".equals(role) && !resource.getOwner().getId().equals(user.getId())) {
            throw new RuntimeException("Erreur: Accès refusé à cette ressource.");
        }

        return new ResourceDto(resource);
    }

    @Override
    public ResourceDto updateResource(String id, String title, String description) {
        Resource resource = resourceRepository.findById(UUID.fromString(id))
                .orElseThrow(() -> new RuntimeException("Erreur: Ressource non trouvée"));

        User user = getCurrentAuthenticatedUser();
        String role = getCurrentUserRole();

        if (!"ROLE_ADMIN".equals(role) && !resource.getOwner().getId().equals(user.getId())) {
            throw new RuntimeException("Erreur: Accès refusé à cette ressource.");
        }

        resource.setTitle(title);
        resource.setDescription(description);

        resource = resourceRepository.save(resource);
        return new ResourceDto(resource);
    }

    @Override
    public OperationResponse deleteResource(String id) {
        Resource resource = resourceRepository.findById(UUID.fromString(id))
                .orElseThrow(() -> new RuntimeException("Erreur: Ressource non trouvée"));

        User user = getCurrentAuthenticatedUser();
        String role = getCurrentUserRole();

        if (!"ROLE_ADMIN".equals(role) && !resource.getOwner().getId().equals(user.getId())) {
            return new OperationResponse(false, "Erreur: Accès refusé.");
        }

        resourceRepository.delete(resource);
        return new OperationResponse(true, "Ressource supprimée avec succès via SOAP.");
    }

    @Override
    public ResourceDto uploadFile(String id, String fileName, byte[] fileData) {
        Resource resource = resourceRepository.findById(UUID.fromString(id))
                .orElseThrow(() -> new RuntimeException("Erreur: Ressource non trouvée"));

        User user = getCurrentAuthenticatedUser();
        String role = getCurrentUserRole();

        if (!"ROLE_ADMIN".equals(role) && !resource.getOwner().getId().equals(user.getId())) {
            throw new RuntimeException("Erreur: Accès refusé pour uploader un fichier sur cette ressource.");
        }

        try {
            Path uploadPath = Paths.get(uploadDir).toAbsolutePath().normalize();
            Files.createDirectories(uploadPath);

            String uniqueFileName = UUID.randomUUID().toString() + "_" + fileName;
            Path targetLocation = uploadPath.resolve(uniqueFileName);
            
            Files.write(targetLocation, fileData);
            
            // Pour des raisons de simplicité d'infrastructure, l'URL pointera vers le port 8080 (REST File Controller)
            // qui gère déjà le téléchargement public de fichiers.
            String fileUrl = "http://localhost:8080/api/files/" + uniqueFileName;
            resource.setFileUrl(fileUrl);
            
            resource = resourceRepository.save(resource);
            return new ResourceDto(resource);

        } catch (IOException ex) {
            throw new RuntimeException("Erreur SOAP: Impossible d'enregistrer le fichier sur le disque.", ex);
        }
    }
}
