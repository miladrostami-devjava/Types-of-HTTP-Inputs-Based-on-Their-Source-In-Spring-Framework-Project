package com.orgazination.controller;


import com.orgazination.dto.UserRequestDTO;
import com.orgazination.dto.UserResponseDTO;
import com.orgazination.service.UserService;
import com.orgazination.wrapper.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
@Tag(name = "User Management", description = "APIs for creating, updating, and retrieving users")
public class UserController {

    private final UserService userService;
    public UserController(UserService userService){
        this.userService = userService;
    }

    @Operation(summary = "Create a new user", description = "Creates a new user with basic details such as name, age, email, active status, and role")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "User created successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    @PostMapping("/create")
    public ApiResponse<UserResponseDTO> createUser(
            @Parameter(description = "First name of the user", required = true) @Valid @RequestParam String firstName,
            @Parameter(description = "Last name of the user", required = true) @Valid @RequestParam String lastName,
            @Parameter(description = "Age of the user", required = true) @Valid @RequestParam Integer age,
            @Parameter(description = "Email address of the user", required = true) @Valid @RequestParam String email,
            @Parameter(description = "Is user active") @RequestParam Boolean active,
            @Parameter(description = "Role of the user") @RequestParam String role
    ){
        UserRequestDTO dto = new UserRequestDTO(firstName, lastName, age, email, active, null, null, null, null);
        UserResponseDTO response = userService.createUser(dto);
        return ApiResponse.success(response);
    }

    @Operation(summary = "Get all users", description = "Retrieves a list of all users in the system")
    @GetMapping
    public ApiResponse<List<UserResponseDTO>> getAllUsers(){
        return ApiResponse.success(userService.getAllUsers());
    }
}
