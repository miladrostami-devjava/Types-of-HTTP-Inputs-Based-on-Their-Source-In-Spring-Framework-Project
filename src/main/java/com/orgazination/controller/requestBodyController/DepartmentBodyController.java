package com.orgazination.controller.requestBodyController;


import com.orgazination.dto.DepartmentDTO;
import com.orgazination.service.DepartmentService;
import com.orgazination.wrapper.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/body/departments")
@Tag(name = "Department Management based on @RequestBody",
        description = "APIs for managing departments with support for JSON and XML formats")
public class DepartmentBodyController {

    private final DepartmentService departmentService;

    public DepartmentBodyController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @Operation(summary = "Create a new department (JSON or XML)")
    @PostMapping(path = "/create", consumes = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE }, produces = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE })
    public ApiResponse<DepartmentDTO> createDepartment(
            @Parameter(description = "Department data in JSON or XML format", required = true)
            @Valid @RequestBody DepartmentDTO dto) {
        DepartmentDTO result = departmentService.createDepartment(dto);
        return ApiResponse.success(result);
    }
    @Operation(summary = "Create department – JSON only")
    @PostMapping(path = "/create/json", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ApiResponse<DepartmentDTO> createDepartmentJson(@Valid @RequestBody DepartmentDTO dto) {
        return ApiResponse.success(departmentService.createDepartment(dto));
    }

    @Operation(summary = "Create department – XML only")
    @PostMapping(path = "/create/xml", consumes = MediaType.APPLICATION_XML_VALUE, produces = MediaType.APPLICATION_XML_VALUE)
    public ApiResponse<DepartmentDTO> createDepartmentXml(@Valid @RequestBody DepartmentDTO dto) {
        return ApiResponse.success(departmentService.createDepartment(dto));
    }

    @Operation(summary = "Bulk create departments")
    @PostMapping(path = "/bulk", consumes = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE }, produces = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE })
    public ApiResponse<List<DepartmentDTO>> bulkCreate(
            @Parameter(description = "List of departments")
            @Valid @RequestBody List<@Valid DepartmentDTO> dtos) {
        List<DepartmentDTO> result = departmentService.createDepartmentsBulk(dtos);
        return ApiResponse.success(result);
    }

    @Operation(summary = "Partial update of a department")
    @PatchMapping(path = "/{id}", consumes = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE }, produces = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE })
    public ApiResponse<DepartmentDTO> partialUpdate(
            @Parameter(description = "Department ID")
            @PathVariable Long id,
            @Parameter(description = "Fields to update (partial)")
            @RequestBody Map<String, Object> updates) {
        DepartmentDTO dto = departmentService.updatePartial(id, updates);
        return ApiResponse.success(dto);
    }
}

