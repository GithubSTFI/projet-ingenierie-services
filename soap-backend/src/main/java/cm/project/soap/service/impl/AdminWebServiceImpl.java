package cm.project.soap.service.impl;

import cm.project.soap.dto.OperationResponse;
import cm.project.soap.dto.UserDto;
import cm.project.soap.entity.User;
import cm.project.soap.repository.UserRepository;
import cm.project.soap.service.AdminWebService;
import jakarta.jws.WebService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

// d:/Bureau/Dev-ing-service/soap-backend/src/main/java/cm/project/soap/service/impl/AdminWebServiceImpl.java

@Service
@WebService(endpointInterface = "cm.project.soap.service.AdminWebService")
public class AdminWebServiceImpl implements AdminWebService {

    private final UserRepository userRepository;

    public AdminWebServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<UserDto> getAllUsers() {
        return userRepository.findAll().stream()
                .map(UserDto::new)
                .collect(Collectors.toList());
    }

    @Override
    public UserDto getUser(String id) {
        User user = userRepository.findById(UUID.fromString(id))
                .orElseThrow(() -> new RuntimeException("Erreur: Utilisateur non trouvé"));
        return new UserDto(user);
    }

    @Override
    public OperationResponse updateUserRole(String id, String role) {
        User user = userRepository.findById(UUID.fromString(id))
                .orElseThrow(() -> new RuntimeException("Erreur: Utilisateur non trouvé"));
        user.setRole(role);
        userRepository.save(user);
        return new OperationResponse(true, "Rôle mis à jour avec succès.");
    }

    @Override
    public OperationResponse deleteUser(String id) {
        userRepository.deleteById(UUID.fromString(id));
        return new OperationResponse(true, "Utilisateur supprimé avec succès.");
    }
}
