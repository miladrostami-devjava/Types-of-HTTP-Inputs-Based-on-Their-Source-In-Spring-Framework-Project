package com.orgazination.dto;

import com.orgazination.enums.Role;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public record UserResponseDTO(
        Long id,
        String firstName,
        String lastName,
        Integer age,
        String email,
        Boolean active,
        LocalDateTime registeredAt,
        Role role,
        List<String> tags,
        Map<String, String> metadata,
        Long organizationId
) {}

