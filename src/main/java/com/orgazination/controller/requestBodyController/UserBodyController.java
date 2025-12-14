package com.orgazination.controller.requestBodyController;



import com.orgazination.dto.UserRequestDTO;
import com.orgazination.dto.UserResponseDTO;
import com.orgazination.service.UserService;
import com.orgazination.wrapper.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/body/users")
@Tag(
        name = "User Management (RequestBody) based on @RequestBody",
        description = "Advanced user management APIs supporting JSON/XML content negotiation, bulk operations, and partial updates, and explicit format endpoints"
)
public class UserBodyController {

    private final UserService userService;

    public UserBodyController(UserService userService) {
        this.userService = userService;
    }

    // ------------------------------------------------------------------
    // A) Content Negotiation endpoint (accepts JSON or XML based on Content-Type,
    //    responds based on Accept header - produces both json and xml)
    // ------------------------------------------------------------------
    @Operation(
            summary = "Create a user – Content Negotiation (JSON or XML)",
            description = "Automatically detects input format (JSON/XML) based on Content-Type header and responds in the format specified by Accept header"
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "User created successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiResponse.class))),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid or malformed request body"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "415", description = "Unsupported media type in Content-Type header")
    })
    @PostMapping(
            path = "/create",
            consumes = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE },
            produces = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE }
    )
    public ApiResponse<UserResponseDTO> createUserNegotiation(
            @Parameter(description = "User data in JSON or XML format", required = true)
            @Valid @RequestBody UserRequestDTO dto
    ) {
        UserResponseDTO response = userService.createAnUser(dto);
        return ApiResponse.success(response);
    }

    // ------------------------------------------------------------------
    // B) JSON-only endpoint
    // ------------------------------------------------------------------
    @Operation(summary = "Create a user – JSON only")
    @PostMapping(
            path = "/create/json",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ApiResponse<UserResponseDTO> createUserJson(
            @Valid @RequestBody UserRequestDTO dto
    ) {
        UserResponseDTO response = userService.createAnUser(dto);
        return ApiResponse.success(response);
    }

    // ------------------------------------------------------------------
    // C) XML-only endpoint
    // ------------------------------------------------------------------
    @Operation(summary = "Create a user – XML only")
    @PostMapping(
            path = "/create/xml",
            consumes = MediaType.APPLICATION_XML_VALUE,
            produces = MediaType.APPLICATION_XML_VALUE
    )
    public ApiResponse<UserResponseDTO> createUserXml(
            @Valid @RequestBody UserRequestDTO dto
    ) {
        UserResponseDTO response = userService.createAnUser(dto);
        return ApiResponse.success(response);
    }

    // ------------------------------------------------------------------
    // Bulk create — accepts list in request body (JSON or XML depending on content negotiation)
    // Example JSON body: [ {UserRequestDTO}, {UserRequestDTO} ]
    // Example XML body:
    // <Users>
    //   <user>...</user>
    //   <user>...</user>
    // </Users>
    // ------------------------------------------------------------------
    @Operation(
            summary = "Bulk create users",
            description = "Creates multiple users in a single request. Accepts a list/array of UserRequestDTO in JSON or XML format"
    )
    @io.swagger.v3.oas.annotations.responses.ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Users created successfully", content = {
                    @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiResponse.class),
                            examples = @ExampleObject(name = "Bulk JSON Example", value = """
                                    [
                                      {
                                        "firstName": "Ali",
                                        "lastName": "Ahmadi",
                                        "age": 32,
                                        "email": "ali@example.com",
                                        "active": true,
                                        "role": "ADMIN",
                                        "tags": ["java","spring"],
                                        "metadata": { "department": "Backend" },
                                        "organizationId": 1
                                      }
                                    ]
                                    """)),
                    @Content(mediaType = "application/xml",
                            examples = @ExampleObject(name = "Bulk XML Example", value = """
                                    <List>
                                      <item>
                                        <firstName>Ali</firstName>
                                        <lastName>Ahmadi</lastName>
                                        <age>32</age>
                                        <email>ali@example.com</email>
                                        <active>true</active>
                                        <role>ADMIN</role>
                                        <tags>java</tags>
                                        <tags>spring</tags>
                                        <metadata>
                                          <entry><key>department</key><value>Backend</value></entry>
                                        </metadata>
                                        <organizationId>1</organizationId>
                                      </item>
                                    </List>
                                    """))
            }),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "One or more users in the list are invalid")

    }  )
    @PostMapping(
            path = "/bulk",
            consumes = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE },
            produces = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE }
    )
    public ApiResponse<List<UserResponseDTO>> bulkCreateUsers(
            @Parameter(description = "List of users to create (array in JSON, wrapped element in XML)", required = true)
            @Valid @RequestBody List<@Valid UserRequestDTO> dtos
    ) {
        List<UserResponseDTO> responses = userService.createUsersBulk(dtos);
        return ApiResponse.success(responses);
    }

    // ------------------------------------------------------------------
    // Partial update (PATCH) using RequestBody as Map (JSON or XML)
    // Example JSON:
    // { "firstName": "Ali", "age": 35 }
    // ------------------------------------------------------------------
    @Operation(
            summary = "Partial update of a user (PATCH)",
            description = "Updates only the fields provided in the request body. Supports both JSON and XML formats"
    )
    @io.swagger.v3.oas.annotations.responses.ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "User partially updated successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "User with specified ID not found"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid field name or value type")
    })
    @PatchMapping(
            path = "/{id}",
            consumes = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE },
            produces = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE }
    )
    public ApiResponse<UserResponseDTO> partialUpdateUser(
            @Parameter(description = "ID of the user to update")
            @PathVariable Long id,
            @Parameter(description = "Map of fields to update (e.g., {\"firstName\": \"NewName\", \"age\": 30})")
            @RequestBody Map<String, Object> updates
    ) {
        UserResponseDTO dto = userService.updatePartial(id, updates);
        return ApiResponse.success(dto);
    }

    // ------------------------------------------------------------------
    // Import users from XML list (explicit endpoint)
    // (If Content Negotiation is used, previous bulk endpoint handles it;
    //  this endpoint demonstrates explicit XML import path)
    // ------------------------------------------------------------------
    @Operation(
            summary = "Import users from XML (explicit)",
            description = "Dedicated endpoint for importing a list of users specifically in XML format (useful for legacy integrations)"
    )
    @io.swagger.v3.oas.annotations.responses.ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Users imported successfully from XML"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid XML structure")
    })
    @PostMapping(
            path = "/import/xml",
            consumes = MediaType.APPLICATION_XML_VALUE,
            produces = MediaType.APPLICATION_XML_VALUE
    )
    public ApiResponse<List<UserResponseDTO>> importUsersXml(
            @Parameter(description = "List of users wrapped in XML root element", required = true)
            @RequestBody List<UserRequestDTO> dtos
    ) {
        List<UserResponseDTO> responses = userService.createUsersBulk(dtos);
        return ApiResponse.success(responses);
    }
}
