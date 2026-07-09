package com.WorkWave.JobPortal.Repository;

import com.WorkWave.JobPortal.Model.Jobs;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobRepo extends JpaRepository<Jobs,Long> {
}
