package com.gpsolutions.travel_company.exception;

public class DuplicateHotelException extends RuntimeException {

    public DuplicateHotelException(String name) {
        super("Hotel with name '" + name + "' already exists");
    }
}