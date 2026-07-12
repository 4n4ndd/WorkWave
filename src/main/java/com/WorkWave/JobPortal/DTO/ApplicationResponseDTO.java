package com.WorkWave.JobPortal.DTO;

import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationResponseDTO {

    private Long applicationId;

    private Long userId;

    private String applicantName;

    private Long jobId;

    private String jobTitle;

    private String status;

    private LocalDateTime appliedAt;

    private String resumeUrl;
}