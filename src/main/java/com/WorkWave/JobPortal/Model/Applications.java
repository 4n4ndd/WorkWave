package com.WorkWave.JobPortal.Model;

import com.WorkWave.JobPortal.Enum.ApplicationStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "applications")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Applications {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String userEmail;

    private String jobTitle;

    @Enumerated(EnumType.STRING)
    private ApplicationStatus status;

    private String appliedDate;

    private String resumeUrl;

    private String coverLetter;
}
