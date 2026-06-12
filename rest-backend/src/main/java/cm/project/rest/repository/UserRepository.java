package cm.project.rest.repository;

import cm.project.rest.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

// d:/Bureau/Dev-ing-service/rest-backend/src/main/java/cm/project/rest/repository/UserRepository.java

/**
 * Interface de repository pour l'entité User, gérée par Spring Data JPA.
 */
@Repository
public interface UserRepository extends JpaRepository<User, UUID> {

    /**
     * Recherche un utilisateur par son nom d'utilisateur.
     * @param username le nom d'utilisateur
     * @return un Optional contenant l'utilisateur s'il existe
     */
    Optional<User> findByUsername(String username);

    /**
     * Vérifie si un nom d'utilisateur existe déjà.
     * Utile lors de l'inscription.
     * @param username le nom d'utilisateur
     * @return true si l'utilisateur existe, false sinon
     */
    boolean existsByUsername(String username);

    /**
     * Vérifie si une adresse email existe déjà.
     * Utile lors de l'inscription.
     * @param email l'adresse email
     * @return true si l'email existe, false sinon
     */
    boolean existsByEmail(String email);
}
