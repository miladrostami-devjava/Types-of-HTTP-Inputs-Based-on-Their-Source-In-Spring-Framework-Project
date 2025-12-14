package com.orgazination.dto;

import com.orgazination.enums.PermissionLevel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Set;

public record PermissionDTO(
        Long id,
        @NotBlank String code,
        @NotNull PermissionLevel level,
        Set<Long> userIds
) {}