package com.jobtracker.service;

import com.jobtracker.dto.JobApplicationDTO;
import com.jobtracker.dto.StatsDTO;
import com.jobtracker.entity.JobApplication;
import com.jobtracker.entity.JobStatus;
import com.jobtracker.entity.User;
import com.jobtracker.repository.JobApplicationRepository;
import com.jobtracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class JobApplicationService {
    
    private final JobApplicationRepository jobRepo;
    private final UserRepository userRepository;
    
    private User getCurrentUser() {
        String email = SecurityContextHolder.getContext()
            .getAuthentication().getName();
        return userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));
    }
    
    public List<JobApplicationDTO> getAllApplications() {
        User user = getCurrentUser();
        return jobRepo.findByUserIdOrderByCreatedAtDesc(user.getId())
            .stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
    }
    
    public JobApplicationDTO createApplication(JobApplicationDTO dto) {
        User user = getCurrentUser();
        
        JobApplication job = new JobApplication();
        job.setCompanyName(dto.getCompanyName());
        job.setRole(dto.getRole());
        job.setJobLink(dto.getJobLink());
        job.setSalary(dto.getSalary());
        job.setNotes(dto.getNotes());
        job.setDateApplied(dto.getDateApplied());
        job.setStatus(dto.getStatus() != null ? dto.getStatus() : JobStatus.APPLIED);
        job.setFollowUpDate(dto.getDateApplied().plusDays(5)); // Auto follow-up
        job.setInterviewDate(dto.getInterviewDate());
        job.setUser(user);
        
        JobApplication saved = jobRepo.save(job);
        return toDTO(saved);
    }
    
    public JobApplicationDTO updateApplication(Long id, JobApplicationDTO dto) {
        User user = getCurrentUser();
        
        JobApplication job = jobRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Application not found"));
        
        if (!job.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Not authorized");
        }
        
        job.setCompanyName(dto.getCompanyName());
        job.setRole(dto.getRole());
        job.setJobLink(dto.getJobLink());
        job.setSalary(dto.getSalary());
        job.setNotes(dto.getNotes());
        job.setDateApplied(dto.getDateApplied());
        job.setFollowUpDate(dto.getFollowUpDate());
        job.setInterviewDate(dto.getInterviewDate());
        job.setUpdatedAt(LocalDateTime.now());
        
        if (dto.getStatus() != null) {
            job.setStatus(dto.getStatus());
        }
        
        JobApplication saved = jobRepo.save(job);
        return toDTO(saved);
    }
    
    public JobApplicationDTO updateStatus(Long id, JobStatus status) {
        User user = getCurrentUser();
        
        JobApplication job = jobRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Application not found"));
        
        if (!job.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Not authorized");
        }
        
        job.setStatus(status);
        job.setUpdatedAt(LocalDateTime.now());
        
        JobApplication saved = jobRepo.save(job);
        return toDTO(saved);
    }
    
    public void deleteApplication(Long id) {
        User user = getCurrentUser();
        
        JobApplication job = jobRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Application not found"));
        
        if (!job.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Not authorized");
        }
        
        jobRepo.delete(job);
    }
    
    public StatsDTO getStats() {
        User user = getCurrentUser();
        Long userId = user.getId();
        
        long total = jobRepo.countByUserId(userId);
        long hrRound = jobRepo.countByUserIdAndStatus(userId, JobStatus.HR_ROUND);
        long technical = jobRepo.countByUserIdAndStatus(userId, JobStatus.TECHNICAL);
        long offers = jobRepo.countByUserIdAndStatus(userId, JobStatus.OFFER);
        long rejected = jobRepo.countByUserIdAndStatus(userId, JobStatus.REJECTED);
        
        double successRate = total > 0 ? (double) offers / total * 100 : 0;
        
        return new StatsDTO(total, hrRound, technical, offers, rejected, successRate);
    }
    
    public List<JobApplicationDTO> getFollowUpReminders() {
        User user = getCurrentUser();
        return jobRepo.findPendingFollowUps(user.getId(), LocalDate.now())
            .stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
    }
    
    private JobApplicationDTO toDTO(JobApplication job) {
        JobApplicationDTO dto = new JobApplicationDTO();
        dto.setId(job.getId());
        dto.setCompanyName(job.getCompanyName());
        dto.setRole(job.getRole());
        dto.setJobLink(job.getJobLink());
        dto.setSalary(job.getSalary());
        dto.setNotes(job.getNotes());
        dto.setDateApplied(job.getDateApplied());
        dto.setStatus(job.getStatus());
        dto.setFollowUpDate(job.getFollowUpDate());
        dto.setInterviewDate(job.getInterviewDate());
        return dto;
    }
}

