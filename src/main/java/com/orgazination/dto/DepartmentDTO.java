package com.orgazination.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record DepartmentDTO(
        Long id,
        @NotBlank String name,
        @NotNull @Positive Integer floorNumber,

//organizationId represents the ManyToOne relationship with Organization
 @NotNull Long organizationId
) {}
