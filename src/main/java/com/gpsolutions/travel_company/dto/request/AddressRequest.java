package com.gpsolutions.travel_company.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AddressRequest {
    @Positive(message = "House number must be positive")
    private Integer houseNumber;
    
    @NotBlank(message = "Street mustn't be empty")
    private String street;

    @NotBlank(message = "City mustn't be empty")
    private String city;

    @NotBlank(message = "Country mustn't be empty")
    private String country;

    @NotBlank(message = "Post code mustn't be empty")
    @Pattern(regexp = "^\\d{6}$", message = "Belarus post code must contain exactly 6 digits")
    private String postCode;
}
