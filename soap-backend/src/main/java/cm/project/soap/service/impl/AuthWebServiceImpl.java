package cm.project.soap.service.impl;

import cm.project.soap.dto.LoginResponseDto;
import cm.project.soap.dto.OperationResponse;
import cm.project.soap.entity.User;
import cm.project.soap.repository.UserRepository;
import cm.project.soap.security.JwtUtil;
import cm.project.soap.service.AuthWebService;
import jakarta.jws.WebService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

// d:/Bureau/Dev-ing-service/soap-backend/src/main/java/cm/project/soap/service/impl/AuthWebServiceImpl.java
@Service
@WebService(endpointInterface = "cm.project.soap.service.AuthWebService")
public class AuthWebServiceImpl implements AuthWebService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    public AuthWebServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public OperationResponse register(String username, String email, String password) {
        if (userRepository.existsByUsername(username)) {
            return new OperationResponse(false, "Erreur: Ce nom d'utilisateur est déjà pris.");
        }
        if (userRepository.existsByEmail(email)) {
            return new OperationResponse(false, "Erreur: Cet email est déjà utilisé.");
        }

        User user = new User.Builder()
                .username(username)
                .email(email)
                .password(passwordEncoder.encode(password))
                .role("ROLE_USER")
                .build();

        userRepository.save(user);
        return new OperationResponse(true, "Utilisateur inscrit avec succès via SOAP.");
    }

    @Override
    public LoginResponseDto login(String username, String password) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(username, password)
            );

            String role = authentication.getAuthorities().stream()
                    .findFirst()
                    .map(auth -> auth.getAuthority())
                    .orElse("ROLE_USER");

            String token = jwtUtil.generateToken(username, role);

            return new LoginResponseDto(token, username, role);
        } catch (org.springframework.security.core.AuthenticationException e) {
            throw new RuntimeException("Erreur: Identifiants incorrects.");
        }
    }
}
