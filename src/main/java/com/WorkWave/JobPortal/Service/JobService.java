package com.WorkWave.JobPortal.Service;

import com.WorkWave.JobPortal.Exception.JobNotFoundException;
import com.WorkWave.JobPortal.Model.Jobs;
import com.WorkWave.JobPortal.Repository.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {
    @Autowired
    private JobRepo jobRepo;

    public String createJobs(Jobs jobs) {
        jobRepo.save(jobs);
        return "Job Created Successfully";
    }

    public List<Jobs> getAll() {
        return jobRepo.findAll();
    }

    public Jobs getById(Long id) {
        return jobRepo.findById(id).orElseThrow(()->new JobNotFoundException("Jobs Not Found"));
    }

    public Jobs updateJobById(Long id, Jobs job) {
        Jobs updatedJob = jobRepo.findById(id).orElseThrow(()->new JobNotFoundException("No such Job for this id"));
        if (!id.equals(job.getId())) {
            throw new RuntimeException("Path ID and Body ID do not match");
        }
        //updatedJob.setId(job.getId());
        updatedJob.setJobType(job.getJobType());
        updatedJob.setCompany(job.getCompany());
        updatedJob.setDescription(job.getDescription());
        updatedJob.setLocation(job.getLocation());
        updatedJob.setExperienceRequired(job.getExperienceRequired());
        updatedJob.setTitle(job.getTitle());
        return jobRepo.save(updatedJob);
    }

    public boolean deleteJobById(Long id) {
        if(!jobRepo.existsById(id)){
            throw new JobNotFoundException("No such Jobs");
        }
         jobRepo.deleteById(id);
        return true;
    }
}
