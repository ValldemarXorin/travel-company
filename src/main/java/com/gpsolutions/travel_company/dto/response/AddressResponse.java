package com.gpsolutions.travel_company.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AddressResponse {
    private Integer houseNumber;
    private String street;
    private String city;
    private String country;
    private String postCode;
}
