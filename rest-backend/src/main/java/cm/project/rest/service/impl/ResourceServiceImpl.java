package cm.project.rest.service.impl;

import cm.project.rest.dto.ResourceRequest;
import cm.project.rest.dto.ResourceResponse;
import cm.project.rest.entity.Resource;
import cm.project.rest.entity.User;
import cm.project.rest.repository.ResourceRepository;
import cm.project.rest.repository.UserRepository;
import cm.project.rest.service.ResourceService;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

// d:/Bureau/Dev-ing-service/rest-backend/src/main/java/cm/project/rest/service/impl/ResourceServiceImpl.java

@Service
public class ResourceServiceImpl implements ResourceService {

    private final ResourceRepository resourceRepository;
    private final UserRepository userRepository;

    public ResourceServiceImpl(ResourceRepository resourceRepository, UserRepository userRepository) {
        this.resourceRepository = resourceRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public ResourceResponse createResource(ResourceRequest request, String username) {
        User owner = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        Resource resource = Resource.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .owner(owner)
                .build();

        resource = resourceRepository.save(resource);
        return new ResourceResponse(resource);
    }

    @Override
    public ResourceResponse getResource(UUID id, String username, String role) {
        Resource resource = findResourceById(id);
        checkAccess(resource, username, role);
        return new ResourceResponse(resource);
    }

    @Override
    public List<ResourceResponse> getAllResources(String username, String role) {
        List<Resource> resources;
        if ("ROLE_ADMIN".equals(role)) {
            resources = resourceRepository.findAll();
        } else {
            User owner = userRepository.findByUsername(username)
                    .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
            resources = resourceRepository.findByOwner(owner);
        }
        return resources.stream().map(ResourceResponse::new).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ResourceResponse updateResource(UUID id, ResourceRequest request, String username, String role) {
        Resource resource = findResourceById(id);
        checkAccess(resource, username, role);

        resource.setTitle(request.getTitle());
        resource.setDescription(request.getDescription());
        resource = resourceRepository.save(resource);

        return new ResourceResponse(resource);
    }

    @Override
    @Transactional
    public void deleteResource(UUID id, String username, String role) {
        Resource resource = findResourceById(id);
        checkAccess(resource, username, role);
        resourceRepository.delete(resource);
    }

    @Override
    @Transactional
    public ResourceResponse attachFileToResource(UUID id, String fileUrl, String username, String role) {
        Resource resource = findResourceById(id);
        checkAccess(resource, username, role);
        resource.setFileUrl(fileUrl);
        resource = resourceRepository.save(resource);
        return new ResourceResponse(resource);
    }

    private Resource findResourceById(UUID id) {
        return resourceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ressource non trouvée avec l'id : " + id));
    }

    private void checkAccess(Resource resource, String username, String role) {
        if (!"ROLE_ADMIN".equals(role) && !resource.getOwner().getUsername().equals(username)) {
            throw new AccessDeniedException("Accès refusé : vous n'êtes pas le propriétaire de cette ressource");
        }
    }
}
