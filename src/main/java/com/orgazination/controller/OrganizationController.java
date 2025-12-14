package com.orgazination.controller;


import com.orgazination.dto.OrganizationDTO;
import com.orgazination.service.OrganizationService;
import com.orgazination.wrapper.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/organizations")
@RequiredArgsConstructor
@Tag(name = "Organization Management", description = "APIs to manage organizations and their related data")
public class OrganizationController {

    private final OrganizationService organizationService;

    @Operation(summary = "Create an organization", description = "Creates a new organization with a name, type, and active status")
    @PostMapping("/create")
    public ApiResponse<OrganizationDTO> createOrganization(
            @Parameter(description = "Organization name", required = true) @RequestParam String name,
            @Parameter(description = "Organization type", required = true) @RequestParam String type,
            @Parameter(description = "Is organization active") @RequestParam(required = false) Boolean active
    ) {
        OrganizationDTO dto = new OrganizationDTO(null, name, Enum.valueOf(com.orgazination.enums.OrganizationType.class, type), active, null, null);
        return ApiResponse.success(organizationService.createOrganization(dto));
    }

    @Operation(summary = "Update an organization", description = "Updates the details of an existing organization")
    @PutMapping("/update")
    public ApiResponse<OrganizationDTO> updateOrganization(
            @Parameter(description = "Organization ID", required = true) @RequestParam Long id,
            @Parameter(description = "Organization name", required = true) @RequestParam String name,
            @Parameter(description = "Organization type", required = true) @RequestParam String type,
            @Parameter(description = "Is organization active") @RequestParam(required = false) Boolean active
    ) {
        OrganizationDTO dto = new OrganizationDTO(id, name, Enum.valueOf(com.orgazination.enums.OrganizationType.class, type), active, null, null);
        return ApiResponse.success(organizationService.updateOrganization(id, dto));
    }

    @Operation(summary = "Get an organization by ID", description = "Retrieves organization details using its unique ID")
    @GetMapping("/get")
    public ApiResponse<OrganizationDTO> getOrganization(@Parameter(description = "Organization ID")@RequestParam Long id) {
        return ApiResponse.success(organizationService.getOrganization(id));
    }

    @Operation(summary = "Get all organizations", description = "Retrieves all organizations in the system")
    @GetMapping("/all")
    public ApiResponse<List<OrganizationDTO>> getAllOrganizations() {
        return ApiResponse.success(organizationService.getAllOrganizations());
    }

    @Operation(summary = "Delete an organization", description = "Deletes an organization by ID")
    @DeleteMapping("/delete")
    public ApiResponse<String> deleteOrganization(@Parameter(description = "Organization ID")@RequestParam Long id) {
        organizationService.deleteOrganization(id);
        return ApiResponse.success("Organization deleted successfully");
    }

    @Operation(summary = "Get an organization by ID", description = "Retrieves organization details using its unique ID")
    @GetMapping("/get-organization-by-id/{id}")
    public ApiResponse<OrganizationDTO> getOrganizationById(@Parameter(description ="Organization ID")
                                                            @PathVariable  Long id){
        return ApiResponse.success(organizationService.getOrganization(id));
    }

}
