package com.WorkWave.JobPortal.DTO;

import com.WorkWave.JobPortal.Enum.Role;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponse {

    private String token;

    private String name;

    private String email;

    private Role role;
}