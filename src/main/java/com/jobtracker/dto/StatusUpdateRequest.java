package com.jobtracker.dto;

import com.jobtracker.entity.JobStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class StatusUpdateRequest {
    
    @NotNull(message = "Status is required")
    private JobStatus status;

    // Getter
    public JobStatus getStatus() {
        return status;
    }

    // Setter
    public void setStatus(JobStatus status) {
        this.status = status;
    }
}