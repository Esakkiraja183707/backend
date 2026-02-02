package com.jobtracker.controller;

import com.jobtracker.dto.JobApplicationDTO;
import com.jobtracker.dto.StatsDTO;
import com.jobtracker.dto.StatusUpdateRequest;
import com.jobtracker.service.JobApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class JobApplicationController {
    
    private final JobApplicationService jobService;
    
    @GetMapping
    public ResponseEntity<List<JobApplicationDTO>> getAllApplications() {
        return ResponseEntity.ok(jobService.getAllApplications());
    }
    
    @PostMapping
    public ResponseEntity<JobApplicationDTO> createApplication(
            @Valid @RequestBody JobApplicationDTO dto) {
        return ResponseEntity.ok(jobService.createApplication(dto));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<JobApplicationDTO> updateApplication(
            @PathVariable Long id,
            @Valid @RequestBody JobApplicationDTO dto) {
        return ResponseEntity.ok(jobService.updateApplication(id, dto));
    }
    
    @PatchMapping("/{id}/status")
    public ResponseEntity<JobApplicationDTO> updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody StatusUpdateRequest request) {
        return ResponseEntity.ok(jobService.updateStatus(id, request.getStatus()));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteApplication(@PathVariable Long id) {
        jobService.deleteApplication(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/stats")
    public ResponseEntity<StatsDTO> getStats() {
        return ResponseEntity.ok(jobService.getStats());
    }
    
    @GetMapping("/reminders")
    public ResponseEntity<List<JobApplicationDTO>> getReminders() {
        return ResponseEntity.ok(jobService.getFollowUpReminders());
    }
}