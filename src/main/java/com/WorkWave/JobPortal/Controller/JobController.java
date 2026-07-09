package com.WorkWave.JobPortal.Controller;

import com.WorkWave.JobPortal.Model.Jobs;
import com.WorkWave.JobPortal.Service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/jobs")
public class JobController {
    @Autowired
    private JobService service;

    @PostMapping
    public ResponseEntity<String> postJob(@RequestBody Jobs jobs){
        String response = service.createJobs(jobs);
        return ResponseEntity.ok(response);
    }
    @GetMapping
    public List<Jobs> getAllJobs(){
        return service.getAll();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Jobs> getJobById(@PathVariable Long id){
        Jobs job = service.getById(id);
        return ResponseEntity.ok(job);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Jobs> updateJob(@PathVariable Long id,@RequestBody Jobs job){
        Jobs updatedJob = service.updateJobById(id,job);
        if(updatedJob == null){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        return ResponseEntity.ok(updatedJob);
    }
    @DeleteMapping("/{id}")
    public String deleteJob(@PathVariable Long id){
        boolean isDeleted = service.deleteJobById(id);
        if(!isDeleted){
            return "BAD REQUEST NOT DELETED";
        }
        return "JOB DELETED";
    }
}
