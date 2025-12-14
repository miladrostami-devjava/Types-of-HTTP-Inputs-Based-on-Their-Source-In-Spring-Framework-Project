package com.orgazination.controller.sessioncontroller;


import com.orgazination.dto.UserResponseDTO;
import com.orgazination.service.cookiesservice.UserSessionService;
import com.orgazination.wrapper.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;

@SecurityRequirement(name = "cookieAuth")
@RestController
@RequestMapping("/api/session")
@Tag(
        name = "User Session Management",
        description = "APIs for resolving user context using cookies and session identifiers"
)
public class UserSessionController {

    private final UserSessionService userSessionService;

    public UserSessionController(UserSessionService userSessionService) {
        this.userSessionService = userSessionService;
    }

    @Operation(
            summary = "Get current user by session cookie",
            description = "Retrieves user profile and organization context based on sessionId stored in browser cookie"
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "User session resolved successfully"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "Invalid or missing session cookie"
            )
    })
    @GetMapping("/me")
    public ApiResponse<UserResponseDTO> getCurrentUser(
            @Parameter(
                    description = "Session identifier stored in browser cookie",
                    required = true
            )
            @CookieValue(name = "sessionId", required = true)
            String sessionId
    ) {

        UserResponseDTO user = userSessionService.getUserBySession(sessionId);
        return ApiResponse.success(user);
    }

    @PostMapping("/login")
    public ApiResponse<String> login(HttpServletResponse response) {

        Cookie cookie = new Cookie("sessionId", "1"); // userId = 1
        cookie.setHttpOnly(true);
        cookie.setPath("/");
        cookie.setMaxAge(60 * 60); // 1 hour

        response.addCookie(cookie);

        return ApiResponse.success("Session created");
    }




}

