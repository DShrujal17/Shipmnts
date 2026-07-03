package com.shrujal.placement.Dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ConnectionRequest {

    @NotBlank(message = "toUserId is required")
    private String toUserId;
}
