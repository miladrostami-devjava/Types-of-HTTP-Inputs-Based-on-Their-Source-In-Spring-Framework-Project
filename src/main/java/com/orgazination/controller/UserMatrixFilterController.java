package com.orgazination.controller;

import com.orgazination.dto.UserResponseDTO;
import com.orgazination.enums.Role;
import com.orgazination.service.matrixvariables.UserMatrixFilterService;
import com.orgazination.wrapper.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.MatrixVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/users/filter")
@RequiredArgsConstructor
@Tag(
        name = "User Matrix Filtering",
        description = "APIs for filtering users using Matrix Variables instead of query parameters"
)
public class UserMatrixFilterController {

    private final UserMatrixFilterService filterService;

    @Operation(
            summary = "Filter users using matrix variables",
            description = """
                Filters users based on role, active status, age range, and organization.
                Matrix variables are passed directly in the URL path.
                Example:
                /api/users/filter;role=ADMIN;active=true;minAge=25
                """
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Users filtered successfully"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "Invalid filter parameters"
            )
    })
    @GetMapping
    public ApiResponse<List<UserResponseDTO>> filterUsers(
            @Parameter(description = "User role filter (e.g. ADMIN, USER)")
            @MatrixVariable(required = false) Role role,

            @Parameter(description = "User active status")
            @MatrixVariable(required = false) Boolean active,

            @Parameter(description = "Minimum age")
            @MatrixVariable(required = false) Integer minAge,

            @Parameter(description = "Maximum age")
            @MatrixVariable(required = false) Integer maxAge,

            @Parameter(description = "Organization ID")
            @MatrixVariable(required = false) Long organizationId
    ) {
        return ApiResponse.success(
                filterService.filterUserByMatrix(
                        role, active, minAge, maxAge, organizationId
                )
        );
    }
}

