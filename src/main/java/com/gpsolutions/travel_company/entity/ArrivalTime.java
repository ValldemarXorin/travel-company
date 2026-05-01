package com.gpsolutions.travel_company.entity;

import java.time.LocalTime;


import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ArrivalTime {
    private LocalTime checkIn;
    private LocalTime checkOut;
}
