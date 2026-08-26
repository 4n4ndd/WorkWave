package com.WorkWave.JobPortal.Controller;

import com.WorkWave.JobPortal.Model.Jobs;
import com.WorkWave.JobPortal.Service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    @Autowired
    private JobService service;

    @PostMapping
    public ResponseEntity<String> postJob(@RequestBody Jobs jobs, Authentication authentication) {
        String response = service.createJobs(jobs, authentication.getName());
        return ResponseEntity.ok(response);
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<Jobs> getAllJobs() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Jobs> getJobById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Jobs> updateJob(@PathVariable Long id, @RequestBody Jobs job, Authentication authentication) {
        Jobs updatedJob = service.updateJobById(id, job, authentication.getName());
        return ResponseEntity.ok(updatedJob);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteJob(@PathVariable Long id, Authentication authentication) {
        service.deleteJobById(id, authentication.getName());
        return ResponseEntity.ok("Job Deleted Successfully");
    }
}