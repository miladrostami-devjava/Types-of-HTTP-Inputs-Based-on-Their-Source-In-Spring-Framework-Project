package com.orgazination.dto;

import com.orgazination.enums.Role;

import java.util.Map;

public record UserStatsDTO(
        Integer minAge,
        Integer maxAge,
        Long countActive,
        Map<Role, Long> countByRole
) {}