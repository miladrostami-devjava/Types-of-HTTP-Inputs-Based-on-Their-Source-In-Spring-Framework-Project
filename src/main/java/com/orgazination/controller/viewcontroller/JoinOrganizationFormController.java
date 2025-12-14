package com.orgazination.controller.viewcontroller;

import com.orgazination.dto.UserResponseDTO;
import com.orgazination.dto.formdto.JoinOrganizationForm;
import com.orgazination.service.springmvcmodelservice.OrganizationJoinRequestService;
import com.orgazination.wrapper.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/form/join-org")
@Tag(
        name = "Join Organization (Form API)",
        description = "APIs for submitting join requests using HTML form data"
)
public class JoinOrganizationFormController {

    private final OrganizationJoinRequestService joinService;

    public JoinOrganizationFormController(OrganizationJoinRequestService joinService) {
        this.joinService = joinService;
    }

    @Operation(
            summary = "Submit join request via Form Data",
            description = "Accepts HTML form data and converts it into a JoinOrganizationForm object using @ModelAttribute"
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Request submitted successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid form input")
    })
    @PostMapping(
            value = "/submit",
            consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE
    )
    public ApiResponse<UserResponseDTO> submitJoinRequest(
            @Valid
            @ModelAttribute
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Form fields for joining an organization join request",
                    required = true,
                    content = @Content(
                            mediaType = MediaType.APPLICATION_FORM_URLENCODED_VALUE,
                            schema = @Schema(implementation = JoinOrganizationForm.class)
                    )
            )
            JoinOrganizationForm form
    ) {
        return ApiResponse.success(joinService.processJoinRequest(form));
    }


    @PostMapping(value = "/submit/json", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ApiResponse<UserResponseDTO> submitViaJson(@Valid @RequestBody JoinOrganizationForm form) {
        return ApiResponse.success(joinService.processJoinRequest(form));
    }

}

