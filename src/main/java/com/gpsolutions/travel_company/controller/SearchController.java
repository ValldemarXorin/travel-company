package com.gpsolutions.travel_company.controller;

import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.gpsolutions.travel_company.dto.request.HotelSearchRequest;
import com.gpsolutions.travel_company.dto.response.HotelShortResponse;
import com.gpsolutions.travel_company.service.HotelService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/search")
@Tag(name = "Search", description = "Search hotels by criteria")
public class SearchController {
    private final HotelService hotelService;

    public SearchController(HotelService hotelService) {
        this.hotelService = hotelService;
    }

    @Operation(summary = "Search hotels by criteria (name, brand, city, country, amenities)")
    @GetMapping
    public ResponseEntity<List<HotelShortResponse>> searchHotels(
                                @RequestParam(required = false) String name,
                                @RequestParam(required = false) String brand,
                                @RequestParam(required = false) String city,
                                @RequestParam(required = false) String country,
                                @RequestParam(required = false) List<String> amenities) {
        HotelSearchRequest request = new HotelSearchRequest(
                                     name, 
                                     brand, 
                                     city,
                                     country,
                                     amenities);
        return ResponseEntity.ok(hotelService.getHotelsByCriteria(request));
    }
}
