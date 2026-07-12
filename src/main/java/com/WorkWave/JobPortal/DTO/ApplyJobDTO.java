package com.WorkWave.JobPortal.DTO;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApplyJobDTO {
    @NotNull
    private Long userId;
    @NotNull
    private Long jobId;
    @NotBlank
    private String resume;
    @Size(max = 2000)
    private String coverLetter;
}
