package com.orgazination.dto;


import com.orgazination.enums.OrganizationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record OrganizationDTO(
        Long id,
        @NotBlank String name,
        @NotNull OrganizationType type,
        Boolean active,
        List<Long> userIds,
        List<Long> departmentIds
) {}
