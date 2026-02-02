package com.jobtracker.dto;

import com.jobtracker.entity.JobStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class JobApplicationDTO {
    
    private Long id;
    
    @NotBlank(message = "Company name is required")
    private String companyName;
    
    @NotBlank(message = "Role is required")
    private String role;
    
    private String jobLink;
    
    private String salary;
    
    private String notes;
    
    @NotNull(message = "Date applied is required")
    private LocalDate dateApplied;
    
    private JobStatus status = JobStatus.APPLIED;
    
    private LocalDate followUpDate;
    
    private LocalDateTime interviewDate;

    // Getters
    public Long getId() { return id; }
    public String getCompanyName() { return companyName; }
    public String getRole() { return role; }
    public String getJobLink() { return jobLink; }
    public String getSalary() { return salary; }
    public String getNotes() { return notes; }
    public LocalDate getDateApplied() { return dateApplied; }
    public JobStatus getStatus() { return status; }
    public LocalDate getFollowUpDate() { return followUpDate; }
    public LocalDateTime getInterviewDate() { return interviewDate; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    public void setRole(String role) { this.role = role; }
    public void setJobLink(String jobLink) { this.jobLink = jobLink; }
    public void setSalary(String salary) { this.salary = salary; }
    public void setNotes(String notes) { this.notes = notes; }
    public void setDateApplied(LocalDate dateApplied) { this.dateApplied = dateApplied; }
    public void setStatus(JobStatus status) { this.status = status; }
    public void setFollowUpDate(LocalDate followUpDate) { this.followUpDate = followUpDate; }
    public void setInterviewDate(LocalDateTime interviewDate) { this.interviewDate = interviewDate; }
}