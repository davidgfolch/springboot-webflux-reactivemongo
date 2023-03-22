package com.dgf.booking.model;

import com.dgf.booking.model.validator.DateBooking;
import jakarta.validation.constraints.Pattern;

import java.util.List;

public record Search(
        String searchId,
        @Pattern(regexp = "[a-zA-Z0-9_\\-]{7,}", message = "{jakarta.validation.constraints.hotelId.message}")
        String hotelId,
        @DateBooking
        DateRange checkInOut,
        List<Byte> ages,
        Integer count) {

    public static Search from(String randomUuid, Search search) {
        return new Search(randomUuid, search.hotelId, search.checkInOut, search.ages, search.count);
    }
}
