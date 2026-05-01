package com.gpsolutions.travel_company.dto.request;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class HotelSearchRequest {
    private String name;
    private String brand;
    private String city;
    private String country;
    private List<String> amenities;
}
