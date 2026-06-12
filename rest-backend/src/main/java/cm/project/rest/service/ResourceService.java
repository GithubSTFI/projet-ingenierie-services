package cm.project.rest.service;

import cm.project.rest.dto.ResourceRequest;
import cm.project.rest.dto.ResourceResponse;

import java.util.List;
import java.util.UUID;

// d:/Bureau/Dev-ing-service/rest-backend/src/main/java/cm/project/rest/service/ResourceService.java

/**
 * Interface définissant les opérations sur les ressources.
 */
public interface ResourceService {
    ResourceResponse createResource(ResourceRequest request, String username);
    ResourceResponse getResource(UUID id, String username, String role);
    List<ResourceResponse> getAllResources(String username, String role);
    ResourceResponse updateResource(UUID id, ResourceRequest request, String username, String role);
    void deleteResource(UUID id, String username, String role);
    ResourceResponse attachFileToResource(UUID id, String fileUrl, String username, String role);
}
