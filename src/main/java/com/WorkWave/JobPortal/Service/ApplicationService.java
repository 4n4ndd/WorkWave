package com.WorkWave.JobPortal.Service;

import com.WorkWave.JobPortal.DTO.ApplicationResponseDTO;
import com.WorkWave.JobPortal.DTO.ApplyJobDTO;
import com.WorkWave.JobPortal.Enum.ApplicationStatus;
import com.WorkWave.JobPortal.Exception.*;
import com.WorkWave.JobPortal.Model.*;
import com.WorkWave.JobPortal.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ApplicationService {
    @Autowired
    private ApplicationRepo applicationRepo;
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private JobRepo jobRepo;
    public void applyForJob(ApplyJobDTO apply) {
        User user = userRepo.findById(apply.getUserId()).orElseThrow(()->new UserNotFoundException("User Not Found"));
        Jobs job = jobRepo.findById(apply.getJobId()).orElseThrow(()-> new JobNotFoundException("Job Not Found"));

        Applications applications = new Applications();
        applications.setUser(user);
        applications.setJob(job);
        applications.setStatus(ApplicationStatus.APPLIED);
        applications.setAppliedAt(LocalDateTime.now());
        applications.setResumeUrl(apply.getResume());

        applicationRepo.save(applications);
    }



    public List<ApplicationResponseDTO> getApplicationsByUser(Long userId) {
        User user = userRepo.findById(userId).orElseThrow(()->new UserNotFoundException("User Not Found"));
        List<Applications> applications = applicationRepo.findByUser(user);
        return applications.stream()
                .map(application -> new ApplicationResponseDTO(
                        application.getId(),
                        application.getUser().getId(),
                        application.getUser().getName(),
                        application.getJob().getId(),
                        application.getJob().getTitle(),
                        application.getStatus().name(),
                        application.getAppliedAt(),
                        application.getResumeUrl()
                ))
                .toList();
    }

    public  List<ApplicationResponseDTO> getApplicationsByJob(Long jobId) {
        Jobs job = jobRepo.findById(jobId)
                .orElseThrow(() ->
                        new JobNotFoundException("Job Not Found"));

        List<Applications> applications =
                applicationRepo.findByJob(job);

        return applications.stream()
                .map(application -> new ApplicationResponseDTO(
                        application.getId(),
                        application.getUser().getId(),
                        application.getUser().getName(),
                        application.getJob().getId(),
                        application.getJob().getTitle(),
                        application.getStatus().name(),
                        application.getAppliedAt(),
                        application.getResumeUrl()
                ))
                .toList();
    }
}
