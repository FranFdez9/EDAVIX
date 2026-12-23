package org.iesalixar.daw2.franfernandez.obra_aviso_webapp.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PasswordResetRequestDTO {

    @NotBlank
    @Email
    private String email;
}
