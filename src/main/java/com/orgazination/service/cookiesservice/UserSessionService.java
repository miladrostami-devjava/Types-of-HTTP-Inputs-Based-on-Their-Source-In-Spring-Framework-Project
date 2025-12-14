package com.orgazination.service.cookiesservice;


import com.orgazination.dto.UserResponseDTO;
import com.orgazination.entity.User;
import com.orgazination.mapper.UserMapper;
import com.orgazination.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserSessionService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserSessionService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    /**
     * Resolve user session based on sessionId stored in Cookie
     */
    public UserResponseDTO getUserBySession(String sessionId) {

        // In real systems, sessionId maps to userId via Session Store (Redis, DB)
        Long userId = Long.valueOf(sessionId);

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid session"));

        return userMapper.toDTO(user);
    }
}

