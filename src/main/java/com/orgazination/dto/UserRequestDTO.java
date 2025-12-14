package com.orgazination.dto;


import com.orgazination.enums.Role;
import jakarta.validation.constraints.*;
import java.util.List;
import java.util.Map;
import java.util.Set;

public record UserRequestDTO(
        @NotBlank String firstName,
        @NotBlank String lastName,
        @Positive @Min(1) Integer age,
        @Email String email,
        Boolean active,
        Role role,
        List<String> tags,
        Map<String, String> metadata,
        Long organizationId
) {}
