package com.orgazination.controller.formDataController;


import com.orgazination.service.formDataService.AuthFormService;
import com.orgazination.wrapper.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/form/auth")
@Tag(name = "Form Authentication", description = "Form-based authentication endpoints (application/x-www-form-urlencoded)")
public class AuthFormController {

    private final AuthFormService authFormService;

    public AuthFormController(AuthFormService authFormService) {
        this.authFormService = authFormService;
    }

    @Operation(summary = "Authenticate user using form data",
            description = "Accepts username and password as application/x-www-form-urlencoded and returns an auth token on success")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Authentication successful"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid credentials or request")
    })
    @PostMapping(path = "/login", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE,
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ApiResponse<String> login(
            @Parameter(description = "Username or email", required = true) @RequestParam @NotBlank String username,
            @Parameter(description = "User password", required = true) @RequestParam @NotBlank String password
    ) {
        String token = authFormService.authenticate(username, password);
        return ApiResponse.success(token);
    }
}
