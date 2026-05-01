package com.gpsolutions.travel_company.controller;

import java.net.URI;
import java.util.List;
import java.util.Set;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gpsolutions.travel_company.dto.request.CreateHotelRequest;
import com.gpsolutions.travel_company.dto.response.HotelFullResponse;
import com.gpsolutions.travel_company.dto.response.HotelShortResponse;
import com.gpsolutions.travel_company.service.HotelService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.web.bind.annotation.RequestBody;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/hotels")
@Tag(name = "Hotels", description = "Operations related to hotels")
public class HotelController {
    private final HotelService hotelService;

    public HotelController(HotelService hotelService) {
        this.hotelService = hotelService;
    }

    @Operation(summary = "Get all hotels (short information)")
    @GetMapping
    public ResponseEntity<List<HotelShortResponse>> getAllHotels() {
        return ResponseEntity.ok(hotelService.getAllHotels());
    }

    @Operation(summary = "Get full information about hotel by ID")
    @GetMapping(value = "/{id}",
    produces = "application/json")
    public ResponseEntity<HotelFullResponse> getHotel(@PathVariable Long id) {
        return ResponseEntity.ok(hotelService.getHotel(id));
    }

    @Operation(summary = "Create a new hotel")
    @PostMapping
    public ResponseEntity<HotelShortResponse> createHotel(@RequestBody @Valid CreateHotelRequest request,
                                                          HttpServletRequest servletRequest) {
        HotelShortResponse response = hotelService.createHotel(request);
        URI location = URI.create(servletRequest.getRequestURL() + "/" + response.getId());
        return ResponseEntity
                .created(location)
                .body(response);
    }

    @Operation(summary = "Add list of amenities to hotel")
    @PostMapping(
    value = "/{id}/amenities",
    produces = "application/json",
    consumes = "application/json")
    public ResponseEntity<HotelFullResponse> addAmenities(@PathVariable Long id,
                                                          @RequestBody Set<String> amenities) {
        return ResponseEntity.ok(hotelService.addListAmenitiesToHotel(id, amenities));
    }
}
