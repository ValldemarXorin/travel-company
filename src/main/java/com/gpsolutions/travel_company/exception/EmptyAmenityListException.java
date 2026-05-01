package com.gpsolutions.travel_company.exception;

public class EmptyAmenityListException extends RuntimeException {

    public EmptyAmenityListException() {
        super("Amenity list cannot be empty");
    }
}
