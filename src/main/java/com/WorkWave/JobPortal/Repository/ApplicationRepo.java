package com.WorkWave.JobPortal.Repository;

import com.WorkWave.JobPortal.Model.Applications;
import com.WorkWave.JobPortal.Model.Jobs;
import com.WorkWave.JobPortal.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApplicationRepo extends JpaRepository<Applications,Long> {
    List<Applications> findByUser(User user);

    List<Applications> findByJob(Jobs job);
}
