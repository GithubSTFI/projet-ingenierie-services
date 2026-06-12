package cm.project.rest.repository;

import cm.project.rest.entity.Resource;
import cm.project.rest.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

// d:/Bureau/Dev-ing-service/rest-backend/src/main/java/cm/project/rest/repository/ResourceRepository.java

/**
 * Interface de repository pour l'entité Resource, gérée par Spring Data JPA.
 */
@Repository
public interface ResourceRepository extends JpaRepository<Resource, UUID> {

    /**
     * Récupère la liste des ressources appartenant à un utilisateur spécifique.
     * Utilisé pour la fonctionnalité permettant à un ROLE_USER de lister ses propres ressources.
     * 
     * @param owner l'utilisateur propriétaire des ressources
     * @return liste des ressources associées à l'utilisateur
     */
    List<Resource> findByOwner(User owner);
}
