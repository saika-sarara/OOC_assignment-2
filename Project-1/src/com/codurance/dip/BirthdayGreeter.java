package com.codurance.dip;

import java.time.MonthDay;
import java.util.List;

public class BirthdayGreeter {
    private final EmployeeRepository employeeRepository;
    private final DateProvider dateProvider;
    private final EmailSender emailSender;
    private final BirthdayEmailFactory emailFactory;

    public BirthdayGreeter(
            EmployeeRepository employeeRepository,
            DateProvider dateProvider,
            EmailSender emailSender,
            BirthdayEmailFactory emailFactory
    ) {
        this.employeeRepository = employeeRepository;
        this.dateProvider = dateProvider;
        this.emailSender = emailSender;
        this.emailFactory = emailFactory;
    }

    public void sendGreetings() {
        MonthDay today = dateProvider.todayMonthDay();
        List<Employee> employees = employeeRepository.findEmployeesBornOn(today);

        employees.stream()
                .map(emailFactory::createFor)
                .forEach(emailSender::send);
    }
}