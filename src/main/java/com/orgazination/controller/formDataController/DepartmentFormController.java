package com.orgazination.controller.formDataController;


import com.orgazination.dto.DepartmentDTO;
import com.orgazination.service.DepartmentService;
import com.orgazination.wrapper.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

/**
 * Department creation using form data.
 */
@RestController
@RequestMapping("/api/form/departments")
@Tag(name = "Department Form", description = "Create departments using application/x-www-form-urlencoded")
public class DepartmentFormController {

    private final DepartmentService departmentService;

    public DepartmentFormController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @Operation(summary = "Create a department via form data",
            description = "Creates a department. Expects name, floorNumber and organizationId via form URL encoded.")
    @ApiResponses(value = {
           @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Department created successfully"),
           @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input or organization not found")
    })
    @PostMapping(path = "/create", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE,
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ApiResponse<DepartmentDTO> createDepartment(
            @Parameter(description = "Department name", required = true) @RequestParam @NotBlank String name,
            @Parameter(description = "Floor number", required = true) @RequestParam @NotNull @Positive Integer floorNumber,
            @Parameter(description = "Organization id", required = true) @RequestParam @NotNull Long organizationId
    ) {
        DepartmentDTO dto = new DepartmentDTO(null, name, floorNumber, organizationId);
        DepartmentDTO res = departmentService.createDepartment(dto);
        return ApiResponse.success(res);
    }
}

