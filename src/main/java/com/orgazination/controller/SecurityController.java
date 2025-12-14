package com.orgazination.controller;

import com.orgazination.service.AuthorizationHeaderService;
import com.orgazination.wrapper.ApiResponse;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/security")
@Tag(name = "Security Management", description = "APIs for creating, updating, and retrieving security")
public class SecurityController {


    private final AuthorizationHeaderService authService;

    public SecurityController(AuthorizationHeaderService authService) {
        this.authService = authService;
    }

    @GetMapping("/action-log")
    public ApiResponse<String> logUserAction(
            @Parameter(description = "About Authorization", required = true)  @RequestHeader("Authorization") String authorizationHeader,
            @Parameter(description = "About X-Action-Name", required = true)  @RequestHeader(value = "X-Action-Name", required = false, defaultValue = "UNKNOWN_ACTION") String action
    ){
        String result = authService.validateTokenAndLogAction(authorizationHeader, action);
        return ApiResponse.success(result);
    }

}
