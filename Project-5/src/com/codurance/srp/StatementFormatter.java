package com.codurance.srp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StatementFormatter {
    private static final String STATEMENT_HEADER = "DATE | AMOUNT | BALANCE";

    private final DateFormatter dateFormatter;
    private final AmountFormatter amountFormatter;

    public StatementFormatter(DateFormatter dateFormatter, AmountFormatter amountFormatter) {
        this.dateFormatter = dateFormatter;
        this.amountFormatter = amountFormatter;
    }

    public List<String> format(List<Transaction> transactions) {
        List<String> lines = new ArrayList<>();
        lines.add(STATEMENT_HEADER);

        int balance = 0;
        List<String> transactionLines = new ArrayList<>();

        for (Transaction transaction : transactions) {
            balance += transaction.amount();
            transactionLines.add(formatLine(transaction, balance));
        }

        Collections.reverse(transactionLines);
        lines.addAll(transactionLines);

        return lines;
    }

    private String formatLine(Transaction transaction, int balance) {
        return dateFormatter.format(transaction.date())
                + " | " + amountFormatter.format(transaction.amount())
                + " | " + amountFormatter.format(balance);
    }
}