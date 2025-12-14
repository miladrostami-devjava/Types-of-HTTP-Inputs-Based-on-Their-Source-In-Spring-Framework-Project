package com.orgazination.service.formDataService;


import com.orgazination.entity.User;
import com.orgazination.exception.BadRequestException;
import com.orgazination.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

/**
 * Teaching-oriented simple authentication service.
 * Note: This is a demonstration. Use Spring Security with proper password hashing and JWT in production.
 */
@Service
public class AuthFormService {

    private final UserRepository userRepository;

    public AuthFormService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Very simple authentication:
     * - find user by email (username)
     * - if found and password equals "password" (demo), return a dummy token
     * - otherwise throw BadRequestException
     */
    public String authenticate(String username, String password) {
        if (username == null || password == null) {
            throw new BadRequestException("Username and password are required");
        }

        User user = userRepository.findAll()
                .stream()
                .filter(u -> username.equalsIgnoreCase(u.getEmail()))
                .findFirst()
                .orElseThrow(() -> new BadRequestException("Invalid username or password"));

        // Demo password check (for training). Replace with hashed password check in real systems.
        if (!"password".equals(password)) {
            throw new BadRequestException("Invalid username or password");
        }

        // Generate a demo token (UUID). In production generate a signed JWT.
        return "demo-token-" + UUID.randomUUID();
    }
}
