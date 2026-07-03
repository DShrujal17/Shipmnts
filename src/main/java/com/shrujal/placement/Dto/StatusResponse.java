package com.shrujal.placement.Dto;

import com.shrujal.placement.Entity.StatusType;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class StatusResponse {
    private String id;
    private String fromUserId;
    private String toUserId;
    private StatusType status;
    private LocalDateTime createdAt;
    private LocalDateTime rejectedAt;
    private LocalDateTime acceptedAt;
}
