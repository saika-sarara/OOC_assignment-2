package com.codurance.srp;

import java.util.List;

public class StatementPrinter {
    private final Console console;
    private final StatementFormatter statementFormatter;

    public StatementPrinter(Console console, StatementFormatter statementFormatter) {
        this.console = console;
        this.statementFormatter = statementFormatter;
    }

    public void print(List<Transaction> transactions) {
        for (String line : statementFormatter.format(transactions)) {
            console.printLine(line);
        }
    }
}

