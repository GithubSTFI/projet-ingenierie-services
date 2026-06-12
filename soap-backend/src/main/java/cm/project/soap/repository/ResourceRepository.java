package cm.project.soap.repository;

import cm.project.soap.entity.Resource;
import cm.project.soap.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

// d:/Bureau/Dev-ing-service/soap-backend/src/main/java/cm/project/soap/repository/ResourceRepository.java

@Repository
public interface ResourceRepository extends JpaRepository<Resource, UUID> {
    List<Resource> findByOwner(User owner);
}
