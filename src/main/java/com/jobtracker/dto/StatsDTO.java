package com.jobtracker.dto;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StatsDTO {
    private long totalApplied;
    private long hrRound;
    private long technical;
    private long offers;
    private long rejected;
    private double successRate;
}