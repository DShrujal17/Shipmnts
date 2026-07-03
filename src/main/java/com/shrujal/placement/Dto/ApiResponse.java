package com.shrujal.placement.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ApiResponse<T> {
    private String erorr;
    private String message;
    private T Data;
}
