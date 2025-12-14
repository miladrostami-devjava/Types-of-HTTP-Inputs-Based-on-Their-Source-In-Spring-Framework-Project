package com.orgazination.dto.formdto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Data
public class JoinOrganizationForm {

    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    @Positive
    private Integer age;

    @Email
    private String email;

    @NotNull
    private Long organizationId;
}
