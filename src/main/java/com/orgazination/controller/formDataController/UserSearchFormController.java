package com.orgazination.controller.formDataController;


import com.orgazination.dto.UserResponseDTO;
import com.orgazination.service.formDataService.UserSearchFormService;
import com.orgazination.wrapper.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Search users using application/x-www-form-urlencoded form data for filters.
 */
@RestController
@RequestMapping("/api/form/search")
@Tag(name = "User Search Form", description = "Search users using form-encoded filters")
public class UserSearchFormController {

    private final UserSearchFormService searchService;

    public UserSearchFormController(UserSearchFormService searchService) {
        this.searchService = searchService;
    }

    @Operation(summary = "Search users via form filters",
            description = "Allows searching users using form-encoded filters (minAge, maxAge, active, role, tags(comma-separated), orgId, deptId)")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Search completed"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid parameters")
    })
    @PostMapping(path = "/users", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE,
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ApiResponse<List<UserResponseDTO>> searchUsers(
            @Parameter(description = "First name filter") @RequestParam(required = false) String firstName,
            @Parameter(description = "Last name filter") @RequestParam(required = false) String lastName,
            @Parameter(description = "Minimum age") @RequestParam(required = false) Integer ageFrom,
            @Parameter(description = "Maximum age") @RequestParam(required = false) Integer ageTo,
            @Parameter(description = "Active status") @RequestParam(required = false) Boolean active,
            @Parameter(description = "Role") @RequestParam(required = false) String role,
            @Parameter(description = "Comma-separated tags") @RequestParam(required = false) String tags,
            @Parameter(description = "Organization id") @RequestParam(required = false) Long orgId,
            @Parameter(description = "Department id") @RequestParam(required = false) Long deptId
    ) {
        Set<String> tagSet = tags == null || tags.isBlank() ? null :
                java.util.Arrays.stream(tags.split(",")).map(String::trim).collect(Collectors.toSet());

        List<UserResponseDTO> results = searchService.search(firstName, lastName, ageFrom, ageTo, active, role, tagSet, orgId, deptId);
        return ApiResponse.success(results);
    }
}
