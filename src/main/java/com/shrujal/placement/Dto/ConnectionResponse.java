package com.shrujal.placement.Dto;

import lombok.Data;

@Data
public class ConnectionResponse {
    private String id;
    private String fromUserId;
    private String toUserId;
}
