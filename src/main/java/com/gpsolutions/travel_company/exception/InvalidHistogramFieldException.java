package com.gpsolutions.travel_company.exception;

public class InvalidHistogramFieldException extends RuntimeException {

    public InvalidHistogramFieldException(String field) {
        super("Unsupported histogram field: " + field);
    }
}
