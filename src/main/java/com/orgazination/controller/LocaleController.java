package com.orgazination.controller;

import com.orgazination.service.UserLocaleService;
import com.orgazination.wrapper.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/locale")
@Tag(name = "Locale Management", description = "APIs to retrieve localized messages based on user language")
public class LocaleController {

    private final UserLocaleService localeService;

    public LocaleController(UserLocaleService localeService){
        this.localeService = localeService;
    }

    @GetMapping("/get-message")
    @Operation(
            summary = "Get localized welcome message",
            description = "Returns a welcome message in the language specified by the Accept-Language header. " +
                    "If the header is not provided, the default language will be used."
    )
    public ApiResponse<String> getMessage(
            @Parameter(
                    description = "Language code for localization (e.g., 'en', 'fa'). Optional; default language is used if not provided.",
                    required = false
            )

            @RequestHeader(value = "Accept-Language", required = false) String lang
    ){
        String message = localeService.getLocalizedWelcomeMessage(lang);
        return ApiResponse.success(message);
    }
}
