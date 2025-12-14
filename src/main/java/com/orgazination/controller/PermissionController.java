package com.orgazination.controller;


import com.orgazination.dto.PermissionDTO;
import com.orgazination.service.PermissionService;
import com.orgazination.wrapper.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.Arrays;

@RestController
@RequestMapping("/api/permissions")
@RequiredArgsConstructor
@Tag(name = "Permission Management", description = "APIs to manage user permissions")
public class PermissionController {

    private final PermissionService permissionService;

    @Operation(summary = "Create a permission", description = "Creates a permission with a code, level, and optional associated user IDs")
    @PostMapping("/create")
    public ApiResponse<PermissionDTO> createPermission(
            @Parameter(description = "Permission code", required = true) @RequestParam String code,
            @Parameter(description = "Permission level", required = true) @RequestParam String level,
            @Parameter(description = "Comma-separated user IDs to assign this permission") @RequestParam(required = false) String userIds
    ) {
        Set<Long> ids = userIds == null || userIds.isBlank() ? null :
                Arrays.stream(userIds.split(",")).map(Long::parseLong).collect(Collectors.toSet());
        PermissionDTO dto = new PermissionDTO(null, code, Enum.valueOf(com.orgazination.enums.PermissionLevel.class, level), ids);
        return ApiResponse.success(permissionService.createPermission(dto));
    }

    @Operation(summary = "Update a permission", description = "Updates an existing permission including code, level, and associated users")
    @PutMapping("/update")
    public ApiResponse<PermissionDTO> updatePermission(
            @Parameter(description = "Permission ID", required = true) @RequestParam Long id,
            @Parameter(description = "Permission code", required = true) @RequestParam String code,
            @Parameter(description = "Permission level", required = true) @RequestParam String level,
            @Parameter(description = "Comma-separated user IDs") @RequestParam(required = false) String userIds
    ) {
        Set<Long> ids = userIds == null || userIds.isBlank() ? null :
                Arrays.stream(userIds.split(",")).map(Long::parseLong).collect(Collectors.toSet());
        PermissionDTO dto = new PermissionDTO(id, code, Enum.valueOf(com.orgazination.enums.PermissionLevel.class, level), ids);
        return ApiResponse.success(permissionService.updatePermission(id, dto));
    }

    @Operation(summary = "Get a permission by ID", description = "Retrieves permission details using its unique ID")
    @GetMapping("/get")
    public ApiResponse<PermissionDTO> getPermission(@Parameter(description = "Permission ID") @RequestParam Long id) {
        return ApiResponse.success(permissionService.getPermission(id));
    }

    @Operation(summary = "Get all permissions", description = "Retrieves all permissions available in the system")
    @GetMapping("/all")
    public ApiResponse<List<PermissionDTO>> getAllPermissions() {
        return ApiResponse.success(permissionService.getAllPermissions());
    }

    @Operation(summary = "Delete a permission", description = "Deletes a permission by ID")
    @DeleteMapping("/delete")
    public ApiResponse<String> deletePermission(@Parameter(description = "Permission ID")@RequestParam Long id) {
        permissionService.deletePermission(id);
        return ApiResponse.success("Permission deleted successfully");
    }
}

