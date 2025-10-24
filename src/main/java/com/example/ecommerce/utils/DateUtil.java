package com.example.ecommerce.utils;

import com.example.ecommerce.annotation.Check;

import java.time.Instant;
import java.time.ZoneOffset;

public class DateUtil {

    /**
     * Adds a number of days to a date of type Instant, returning a new Instant.
     *
     * @param baseDate     The base date (Instant)
     * @param daysToAdd    Number of days to add
     * @return Instant with days added
     */
    @Check(validation = "check-expect %s '2025-08-20T14:30:00Z'", args = {"2025-08-05T14:30:00Z", "15"})
//    @Check(validation = "check-expect %s '2025-08-20T14:30:00Z'", args = {"2025-08-05T14:30:00Z", "16"})
    public static Instant addDaysToInstant(Instant baseDate, int daysToAdd) {
        if (baseDate == null) {
            throw new IllegalArgumentException("The base date cannot be null.");
        }

        return baseDate
                .atZone(ZoneOffset.UTC)
                .plusDays(daysToAdd)
                .toInstant();
    }

}
