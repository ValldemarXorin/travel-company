package com.gpsolutions.travel_company.dto.response;

import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ArrivalTimeResponse {
    @JsonFormat(pattern = "HH:mm")
    @Schema(type = "string", example = "14:00", pattern = "HH:mm")
    private LocalTime checkIn;

    @JsonFormat(pattern = "HH:mm")
    @Schema(type = "string", example = "14:00", pattern = "HH:mm")
    private LocalTime checkOut;
}
