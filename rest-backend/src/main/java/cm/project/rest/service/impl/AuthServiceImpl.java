package cm.project.rest.service.impl;

import cm.project.rest.dto.LoginRequest;
import cm.project.rest.dto.LoginResponse;
import cm.project.rest.dto.RegisterRequest;
import cm.project.rest.entity.User;
import cm.project.rest.repository.UserRepository;
import cm.project.rest.security.JwtUtil;
import cm.project.rest.service.AuthService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// d:/Bureau/Dev-ing-service/rest-backend/src/main/java/cm/project/rest/service/impl/AuthServiceImpl.java

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    public AuthServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder,
                           AuthenticationManager authenticationManager, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }

    @Override
    @Transactional
    public void register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new IllegalArgumentException("Le nom d'utilisateur est déjà pris !");
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("L'adresse email est déjà utilisée !");
        }

        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role("ROLE_USER") // Rôle par défaut à l'inscription
                .build();

        userRepository.save(user);
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        // Spring Security vérifie le mot de passe via l'AuthenticationManager
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));

        SecurityContextHolder.getContext().setAuthentication(authentication);

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new IllegalArgumentException("Utilisateur introuvable"));

        String jwt = jwtUtil.generateToken(user.getUsername(), user.getRole());

        return new LoginResponse(jwt, user.getUsername(), user.getEmail(), user.getRole());
    }
}
