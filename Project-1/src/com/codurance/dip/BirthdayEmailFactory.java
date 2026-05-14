package com.codurance.dip;

public class BirthdayEmailFactory {

    public Email createFor(Employee employee) {
        String message = String.format("Happy birthday, dear %s!", employee.getFirstName());
        return new Email(employee.getEmail(), "Happy birthday!", message);
    }
}