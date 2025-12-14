package com.orgazination.controller.formDataController;


import com.orgazination.dto.PermissionDTO;
import com.orgazination.service.PermissionService;
import com.orgazination.wrapper.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Permission creation via form data. Accepts optional comma-separated userIds to assign.
 */
@RestController
@RequestMapping("/api/form/permissions")
@Tag(name = "Permission Form", description = "Create permissions using application/x-www-form-urlencoded")
public class PermissionFormController {

    private final PermissionService permissionService;

    public PermissionFormController(PermissionService permissionService) {
        this.permissionService = permissionService;
    }

    @Operation(summary = "Create permission via form",
            description = "Creates a permission record. Optional comma-separated userIds can be provided to assign users.")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Permission created"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PostMapping(path = "/create", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE,
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ApiResponse<PermissionDTO> createPermission(
            @Parameter(description = "Permission code (e.g., READ, WRITE)", required = true) @RequestParam @NotBlank String code,
            @Parameter(description = "Permission level (LOW, MEDIUM, HIGH)", required = true) @RequestParam @NotNull String level,
            @Parameter(description = "Comma-separated user ids to assign (optional)") @RequestParam(required = false) String userIds
    ) {
        Set<Long> ids = null;
        if (userIds != null && !userIds.isBlank()) {
            ids = Arrays.stream(userIds.split(","))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .map(Long::parseLong)
                    .collect(Collectors.toSet());
        }
        PermissionDTO dto = new PermissionDTO(null, code, com.orgazination.enums.PermissionLevel.valueOf(level), ids);
        PermissionDTO res = permissionService.createPermission(dto);
        return ApiResponse.success(res);
    }
}
