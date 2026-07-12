package com.WorkWave.JobPortal.DTO;

import com.WorkWave.JobPortal.Enum.ApplicationStatus;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateApplication {
    private ApplicationStatus status;

}
