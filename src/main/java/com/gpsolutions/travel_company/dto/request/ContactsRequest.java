package com.gpsolutions.travel_company.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ContactsRequest {
    @NotBlank
    @Pattern(
        regexp = "^(\\+375 \\d{2}|8 0\\d{2}) \\d{3}-\\d{2}-\\d{2}$",
        message = "Phone must match format: +375 17 309-80-00 or 8 017 309-80-00"
    )
    private String phone;

    @NotBlank(message = "Email mustn't be empty")
    @Email(message = "Incorrect email")
    private String email;
}
