package com.WorkWave.JobPortal.DTO;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequest {
    @Email(message = "Enter your Email")
    @NotBlank
    private String email;
    @NotBlank
    private String password;

}
