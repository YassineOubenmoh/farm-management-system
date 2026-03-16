package com.farm.farm_management.services;

import com.farm.farm_management.dtos.AuthenticationRequest;
import com.farm.farm_management.dtos.AuthenticationResponse;
import com.farm.farm_management.dtos.RegisterRequest;
import com.farm.farm_management.dtos.TokenRequest;
import com.farm.farm_management.enums.Role;
import com.farm.farm_management.models.User;
import com.farm.farm_management.repositories.UserRepository;
import io.jsonwebtoken.ExpiredJwtException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class AuthenticationService {

    private static final Logger logger = LoggerFactory.getLogger(AuthenticationService.class);
    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthenticationService(UserRepository repository, PasswordEncoder passwordEncoder, JwtService jwtService, AuthenticationManager authenticationManager) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    @Transactional
    public AuthenticationResponse register(RegisterRequest request) {
        // Check if the email and password aren't null
        if (request.getEmail() == null || request.getEmail().isEmpty() || request.getPassword() == null || request.getPassword().isEmpty()) {
            throw new IllegalArgumentException("Email or Password cannot be empty!");
        }

        // Check if email is already used
        if (isEmailInUse(request.getEmail())) {
            throw new IllegalArgumentException("Email is already in use");
        }

        // Define default values
        String defaultFirstName = "DefaultFirstName";
        String defaultLastName = "DefaultLastName";
        String defaultImageUrl = "Unknown";
        Role defaultRole = Role.MANAGER;
        String defaultPhoneNumber = "000-000-0000";

        // Set values or defaults
        String firstName = request.getFirstname() != null ? request.getFirstname() : defaultFirstName;
        String lastName = request.getLastname() != null ? request.getLastname() : defaultLastName;
        String imageUrl = request.getImageUrl() != null ? request.getImageUrl() : defaultImageUrl;
        Role role = request.getRole() != null ? request.getRole() : defaultRole;
        String phoneNumber = request.getPhoneNumber() != null ? request.getPhoneNumber() : defaultPhoneNumber;

        // Create and save user using the Builder pattern
        User user = new User.Builder()
                .firstname(firstName)
                .lastname(lastName)
                .imageUrl(imageUrl)
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(role)
                .phoneNumber(phoneNumber)
                .build();
        repository.save(user);

        // Generate token with role included
        String jwtToken = jwtService.generateToken(user, user.getRole().name(), user.getId());
        return new AuthenticationResponse(jwtToken);
    }

    @Transactional
    public String refreshToken(TokenRequest tokenRequest) {
        String oldToken = tokenRequest.getOldToken();
        String email = tokenRequest.getEmail();
        try {
            // Check if token is valid
            if (validateToken(oldToken)) {
                throw new RuntimeException("Token is still valid");
            }
        } catch (ExpiredJwtException e) {
            // If the token is expired, proceed to generate a new token
        } catch (Exception e) {
            // Handle other exceptions
            throw new RuntimeException("Invalid token", e);
        }

        // Get user by email
        User user = repository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        String role = user.getRole().name();
        UUID userId = user.getId();
        // Generate new token
        return jwtService.generateToken(user, role, userId);
    }

    @Transactional
    public boolean validateToken(String token) {
        return jwtService.validateToken(token);
    }

    @Transactional
    public AuthenticationResponse authenticate(AuthenticationRequest request) {
        // Authenticate user
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        if (authentication.isAuthenticated()) {
            User user = repository.findByEmail(request.getEmail())
                    .orElseThrow(() -> new UsernameNotFoundException("User not found"));
            String role = user.getRole().name();
            UUID userId = user.getId();
            String jwtToken = jwtService.generateToken(user, role, userId);

            return new AuthenticationResponse(jwtToken);
        } else {
            throw new UsernameNotFoundException("User not found");
        }
    }

    // Check if email is already in use
    @Transactional
    public boolean isEmailInUse(String email) {
        return repository.findByEmail(email).isPresent();
    }
}