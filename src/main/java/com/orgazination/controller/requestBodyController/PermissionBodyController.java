package com.orgazination.controller.requestBodyController;


import com.orgazination.dto.PermissionDTO;
import com.orgazination.service.PermissionService;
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
@RequestMapping("/api/body/permissions")
@Tag(name = "Permission Management based on @RequestBody",
        description = "APIs for managing permissions with full JSON/XML content negotiation support")
public class PermissionBodyController {

    private final PermissionService permissionService;

    public PermissionBodyController(PermissionService permissionService) {
        this.permissionService = permissionService;
    }

    @Operation(summary = "Create a single permission (JSON or XML)",
            description = "Accepts both JSON and XML via content negotiation")
   @io.swagger.v3.oas.annotations.responses.ApiResponses(value = {
           @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Permission created successfully"),
           @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid request payload"),
           @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "415", description = "Unsupported media type")
    })
    @PostMapping(path = "/create", consumes = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE }, produces = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE })
    public ApiResponse<PermissionDTO> createPermission(
            @Parameter(description = "Permission object in JSON or XML format", required = true)
            @Valid @RequestBody PermissionDTO dto) {
        PermissionDTO res = permissionService.createPermission(dto);
        return ApiResponse.success(res);
    }

    @Operation(summary = "Create permission – JSON only")
    @PostMapping(path = "/create/json", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ApiResponse<PermissionDTO> createPermissionJson(@Valid @RequestBody PermissionDTO dto) {
        return ApiResponse.success(permissionService.createPermission(dto));
    }

    @Operation(summary = "Create permission – XML only")
    @PostMapping(path = "/create/xml", consumes = MediaType.APPLICATION_XML_VALUE, produces = MediaType.APPLICATION_XML_VALUE)
    public ApiResponse<PermissionDTO> createPermissionXml(@Valid @RequestBody PermissionDTO dto) {
        return ApiResponse.success(permissionService.createPermission(dto));
    }

    @Operation(summary = "Bulk create permissions", description = "Creates multiple permissions in a single request")
   @io.swagger.v3.oas.annotations.responses.ApiResponses(value = {
           @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Permissions created successfully")
    })
    @PostMapping(path = "/bulk", consumes = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE }, produces = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE })
    public ApiResponse<List<PermissionDTO>> bulkCreate(
            @Parameter(description = "List of permission objects")
            @Valid @RequestBody List<@Valid PermissionDTO> dtos) {
        List<PermissionDTO> res = permissionService.createPermissionsBulk(dtos);
        return ApiResponse.success(res);
    }

    @Operation(summary = "Partial update of a permission", description = "Updates only the provided fields of an existing permission")
   @io.swagger.v3.oas.annotations.responses.ApiResponses(value = {
           @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Permission updated successfully"),
           @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Permission not found")
    })
    @PatchMapping(path = "/{id}", consumes = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE }, produces = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE })
    public ApiResponse<PermissionDTO> partialUpdate(
            @Parameter(description = "Permission ID")
            @PathVariable Long id,
            @Parameter(description = "Fields to update (key-value map)")
            @RequestBody Map<String, Object> updates) {
        PermissionDTO dto = permissionService.updatePartial(id, updates);
        return ApiResponse.success(dto);
    }
}
