package com.codurance.srp;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DateFormatter {
    private static final String DATE_FORMAT = "dd/MM/yyyy";
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern(DATE_FORMAT);

    public String format(LocalDate date) {
        return formatter.format(date);
    }
}