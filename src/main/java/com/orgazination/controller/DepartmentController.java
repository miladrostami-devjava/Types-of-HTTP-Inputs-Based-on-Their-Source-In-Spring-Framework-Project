package com.orgazination.controller;


import com.orgazination.dto.DepartmentDTO;
import com.orgazination.service.DepartmentService;
import com.orgazination.wrapper.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
@RequiredArgsConstructor
@Tag(name = "Department Management", description = "APIs to manage departments within organizations")
public class DepartmentController {

    private final DepartmentService departmentService;

    @Operation(summary = "Create a department", description = "Creates a department under a specific organization")
    @PostMapping("/create")
    public ApiResponse<DepartmentDTO> createDepartment(
            @Parameter(description = "Department name", required = true) @RequestParam String name,
            @Parameter(description = "Floor number where department is located", required = true) @RequestParam Integer floorNumber,
            @Parameter(description = "Organization ID to which this department belongs", required = true) @RequestParam Long organizationId
    ) {
        DepartmentDTO dto = new DepartmentDTO(null, name, floorNumber, organizationId);
        return ApiResponse.success(departmentService.createDepartment(dto));
    }

    @Operation(summary = "Update a department", description = "Updates an existing department")
    @PutMapping("/update")
    public ApiResponse<DepartmentDTO> updateDepartment(
            @Parameter(description = "Department ID", required = true) @RequestParam Long id,
            @Parameter(description = "Department name", required = true) @RequestParam String name,
            @Parameter(description = "Floor number", required = true) @RequestParam Integer floorNumber,
            @Parameter(description = "Organization ID", required = true) @RequestParam Long organizationId
    ) {
        DepartmentDTO dto = new DepartmentDTO(id, name, floorNumber, organizationId);
        return ApiResponse.success(departmentService.updateDepartment(id, dto));
    }

    @Operation(summary = "Get a department by ID", description = "Retrieves department details using its unique ID")
    @GetMapping("/get")
    public ApiResponse<DepartmentDTO> getDepartment(@Parameter(description = "Department ID") @RequestParam Long id) {
        return ApiResponse.success(departmentService.getDepartment(id));
    }

    @Operation(summary = "Get all departments", description = "Retrieves all departments in the system")
    @GetMapping("/all")
    public ApiResponse<List<DepartmentDTO>> getAllDepartments() {
        return ApiResponse.success(departmentService.getAllDepartments());
    }

    @Operation(summary = "Delete a department", description = "Deletes a department by ID")
    @DeleteMapping("/delete")
    public ApiResponse<String> deleteDepartment(@Parameter(description = "Department ID")@RequestParam Long id) {
        departmentService.deleteDepartment(id);
        return ApiResponse.success("Department deleted successfully");
    }
}

