package cm.project.rest.service;

import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

// d:/Bureau/Dev-ing-service/rest-backend/src/main/java/cm/project/rest/service/FileService.java

/**
 * Interface pour le service de gestion des fichiers (upload/download).
 */
public interface FileService {
    /**
     * Stocke un fichier et retourne son nom généré.
     */
    String storeFile(MultipartFile file);

    /**
     * Charge un fichier en tant que ressource téléchargeable.
     */
    Resource loadFileAsResource(String fileName);
}
