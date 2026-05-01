package com.gpsolutions.travel_company.dto.response;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ErrorResponse {
    int status;
    String error;
    String message;
    String path;
    LocalDateTime timestamp;
}
