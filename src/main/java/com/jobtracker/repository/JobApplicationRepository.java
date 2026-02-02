package com.jobtracker.repository;

import com.jobtracker.entity.JobApplication;
import com.jobtracker.entity.JobStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {
    
    List<JobApplication> findByUserIdOrderByCreatedAtDesc(Long userId);
    
    List<JobApplication> findByUserIdAndStatus(Long userId, JobStatus status);
    
    // Stats queries
    long countByUserId(Long userId);
    
    long countByUserIdAndStatus(Long userId, JobStatus status);
    
    // Follow-up reminders
    @Query("SELECT j FROM JobApplication j WHERE j.user.id = :userId " +
           "AND j.followUpDate <= :date AND j.status NOT IN ('OFFER', 'REJECTED')")
    List<JobApplication> findPendingFollowUps(
        @Param("userId") Long userId, 
        @Param("date") LocalDate date
    );
}