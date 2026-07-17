package com.WorkWave.JobPortal.Service;

import com.WorkWave.JobPortal.Exception.JobNotFoundException;
import com.WorkWave.JobPortal.Model.Jobs;
import com.WorkWave.JobPortal.Repository.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    @Autowired
    private JobRepo jobRepo;

    public String createJobs(Jobs jobs, String currentUserEmail) {

        jobs.setCreatedBy(currentUserEmail);

        jobRepo.save(jobs);

        return "Job Created Successfully";
    }

    public List<Jobs> getAll() {
        return jobRepo.findAll();
    }

    public Jobs getById(Long id) {
        return jobRepo.findById(id)
                .orElseThrow(() ->
                        new JobNotFoundException("Job Not Found"));
    }

    public Jobs updateJobById(
            Long id,
            Jobs job,
            String currentUserEmail) {

        Jobs existingJob = jobRepo.findById(id)
                .orElseThrow(() ->
                        new JobNotFoundException("No such Job"));

        if (!existingJob.getCreatedBy().equals(currentUserEmail)) {
            throw new AccessDeniedException(
                    "You are not authorized to update this job"
            );
        }

        existingJob.setTitle(job.getTitle());
        existingJob.setCompany(job.getCompany());
        existingJob.setDescription(job.getDescription());
        existingJob.setLocation(job.getLocation());
        existingJob.setJobType(job.getJobType());
        existingJob.setExperienceRequired(
                job.getExperienceRequired()
        );

        return jobRepo.save(existingJob);
    }

    public void deleteJobById(
            Long id,
            String currentUserEmail) {

        Jobs job = jobRepo.findById(id)
                .orElseThrow(() ->
                        new JobNotFoundException("No such Job"));

        if (!job.getCreatedBy().equals(currentUserEmail)) {
            throw new AccessDeniedException(
                    "You are not authorized to delete this job"
            );
        }

        jobRepo.delete(job);
    }
}