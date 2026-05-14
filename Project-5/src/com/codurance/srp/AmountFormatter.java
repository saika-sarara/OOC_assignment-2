package com.codurance.srp;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class AmountFormatter {
    private static final String AMOUNT_FORMAT = "#.00";
    private final DecimalFormat decimalFormat =
            new DecimalFormat(AMOUNT_FORMAT, DecimalFormatSymbols.getInstance(Locale.UK));

    public String format(int amount) {
        return decimalFormat.format(amount);
    }
}
