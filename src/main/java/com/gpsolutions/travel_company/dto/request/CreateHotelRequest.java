package com.gpsolutions.travel_company.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateHotelRequest {
    @NotBlank(message = "Name mustn'n be empty")
    private String name;
    
    private String description;

    @NotBlank(message = "Brand mustn't be empty")
    private String brand;

    @NotNull(message = "Address mustn't be empty")
    @Valid
    private AddressRequest address;

    @NotNull(message = "Contacts mustn't be empty")
    @Valid
    private ContactsRequest contacts;

    @NotNull(message = "Arrival time mustn't be empty")
    @Valid
    private ArrivalTimeRequest arrivalTime;
}
