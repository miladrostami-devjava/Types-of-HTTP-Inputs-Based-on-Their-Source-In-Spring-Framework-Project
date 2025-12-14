package com.orgazination.controller.requestBodyController;


import com.orgazination.dto.OrganizationDTO;
import com.orgazination.service.OrganizationService;
import com.orgazination.wrapper.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/body/organizations")
@Tag(name = "Organization Management based on @RequestBody",
        description = "APIs for managing organizations with JSON and XML content negotiation")
public class OrganizationBodyController {

    private final OrganizationService organizationService;

    public OrganizationBodyController(OrganizationService organizationService) {
        this.organizationService = organizationService;
    }

    // Content negotiation endpoint
    @Operation(summary = "Create a new organization (JSON or XML)")
    @io.swagger.v3.oas.annotations.responses.ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Organization created successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid request body")
    })
    @PostMapping(
            path = "/create",
            consumes = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE },
            produces = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE }
    )
    public ApiResponse<OrganizationDTO> createOrganization(
            @Parameter(description = "Organization data in JSON or XML", required = true)
            @Valid @RequestBody OrganizationDTO dto
    ) {
        OrganizationDTO result = organizationService.createOrganization(dto);
        return ApiResponse.success(result);
    }

    // JSON-only
    @Operation(summary = "Create organization – JSON only")
    @PostMapping(path = "/create/json", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ApiResponse<OrganizationDTO> createOrganizationJson(@Valid @RequestBody OrganizationDTO dto) {
        return ApiResponse.success(organizationService.createOrganization(dto));
    }

    // XML-only
    @Operation(summary = "Create organization – XML only")
    @PostMapping(path = "/create/xml", consumes = MediaType.APPLICATION_XML_VALUE, produces = MediaType.APPLICATION_XML_VALUE)
    public ApiResponse<OrganizationDTO> createOrganizationXml(@Valid @RequestBody OrganizationDTO dto) {
        return ApiResponse.success(organizationService.createOrganization(dto));
    }

    // Bulk create
    @Operation(summary = "Bulk create organizations")
    @PostMapping(path = "/bulk", consumes = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE }, produces = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE })
    public ApiResponse<List<OrganizationDTO>> bulkCreate(
            @Parameter(description = "List of organizations to create")
            @Valid @RequestBody List<@Valid OrganizationDTO> dtos) {
        List<OrganizationDTO> result = organizationService.createOrganizationsBulk(dtos);
        return ApiResponse.success(result);
    }

    // Partial update
    @Operation(summary = "Partial update of an organization")
    @PatchMapping(path = "/{id}", consumes = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE }, produces = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE })
    public ApiResponse<OrganizationDTO> partialUpdate(
            @Parameter(description = "Organization ID")
            @PathVariable Long id,
            @Parameter(description = "Fields to update")
            @RequestBody Map<String, Object> updates) {
        OrganizationDTO dto = organizationService.updatePartial(id, updates);
        return ApiResponse.success(dto);
    }
}
