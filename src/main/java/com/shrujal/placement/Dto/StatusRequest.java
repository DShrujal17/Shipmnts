package com.shrujal.placement.Dto;

import com.shrujal.placement.Entity.StatusType;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class StatusRequest {

    @NotBlank(message = "Connection id is required")
    private String connectionId;

    @NotBlank(message = "Action is required")
    private StatusType action;
}
