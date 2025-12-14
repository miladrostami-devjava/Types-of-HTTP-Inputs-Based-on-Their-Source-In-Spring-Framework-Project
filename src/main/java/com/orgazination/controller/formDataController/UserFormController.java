package com.orgazination.controller.formDataController;


import com.orgazination.dto.UserRequestDTO;
import com.orgazination.dto.UserResponseDTO;
import com.orgazination.service.UserService;
import com.orgazination.wrapper.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

/**
 * Accepts simple user creation via HTML form (application/x-www-form-urlencoded).
 * Demonstrates @RequestParam based form parameters and also @ModelAttribute usage.
 */
@RestController
@RequestMapping("/api/form/users")
@Tag(name = "User Form", description = "Create users using application/x-www-form-urlencoded form data")
public class UserFormController {

    private final UserService userService;

    public UserFormController(UserService userService) {
        this.userService = userService;
    }

    @Operation(summary = "Create user via form data",
            description = "Creates a new user accepting form parameters (firstName, lastName, age, email, active, role).")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "User created successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Validation failed or invalid input")
    })
    @PostMapping(path = "/create", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE,
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ApiResponse<UserResponseDTO> createUserForm(
            @Parameter(description = "First name", required = true) @RequestParam @NotBlank String firstName,
            @Parameter(description = "Last name", required = true) @RequestParam @NotBlank String lastName,
            @Parameter(description = "Age", required = true) @RequestParam @Positive Integer age,
            @Parameter(description = "Email", required = true) @RequestParam @Email String email,
            @Parameter(description = "Active status (true/false)") @RequestParam(required = false, defaultValue = "true") Boolean active,
            @Parameter(description = "Role (ADMIN, USER, MANAGER)") @RequestParam(required = false, defaultValue = "USER") String role
    ) {
        UserRequestDTO dto = new UserRequestDTO(firstName, lastName, age, email, active, com.orgazination.enums.Role.valueOf(role), null, null, null);
        UserResponseDTO response = userService.createAnUser(dto);
        return ApiResponse.success(response);
    }

    /**
     * Alternative: use @ModelAttribute to bind a form object.
     */
    public static class UserForm {
        @NotBlank public String firstName;
        @NotBlank public String lastName;
        @Positive public Integer age;
        @Email public String email;
        public Boolean active = true;
        public String role = "USER";
        public Long organizationId;

        // getters/setters omitted for brevity (if using Spring's binding, public fields work)
    }

    @Operation(summary = "Create user via @ModelAttribute form binding",
            description = "Demonstrates @ModelAttribute binding of form data to a POJO.")
    @PostMapping(path = "/create/model", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE,
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ApiResponse<UserResponseDTO> createUserModel(@Valid @ModelAttribute UserForm form) {
        UserRequestDTO dto = new UserRequestDTO(form.firstName, form.lastName, form.age, form.email, form.active, com.orgazination.enums.Role.valueOf(form.role), null, null, form.organizationId);
        UserResponseDTO response = userService.createUser(dto);
        return ApiResponse.success(response);
    }
}

