package com.WorkWave.JobPortal.Controller;

import com.WorkWave.JobPortal.DTO.ApplicationResponseDTO;
import com.WorkWave.JobPortal.DTO.ApplyJobDTO;
import com.WorkWave.JobPortal.Service.ApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {
    @Autowired
    private ApplicationService applicationService;
    @PostMapping("/apply")
    public ResponseEntity<String> applyToJob(@RequestBody ApplyJobDTO apply){
        applicationService.applyForJob(apply);
        return ResponseEntity.ok("Application Submitted Successfully");
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ApplicationResponseDTO>> getApplicationsByUser(
            @PathVariable Long userId) {

        List<ApplicationResponseDTO> applications =
                applicationService.getApplicationsByUser(userId);

        return ResponseEntity.ok(applications);
    }
    @GetMapping("/job/{jobId}")
    public ResponseEntity<List<ApplicationResponseDTO>> getApplicationsByJob(
            @PathVariable Long jobId) {

        return ResponseEntity.ok(
                applicationService.getApplicationsByJob(jobId)
        );
    }
}
