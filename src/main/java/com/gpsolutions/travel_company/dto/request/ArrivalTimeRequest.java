package com.gpsolutions.travel_company.dto.request;

import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ArrivalTimeRequest {
    @NotNull(message = "Check in mustn't be empty")
    @JsonFormat(pattern = "HH:mm")
    @Schema(type = "string", example = "14:00", pattern = "HH:mm")
    private LocalTime checkIn;

    @JsonFormat(pattern = "HH:mm")
    @Schema(type = "string", example = "14:00", pattern = "HH:mm")
    private LocalTime checkOut;
}
