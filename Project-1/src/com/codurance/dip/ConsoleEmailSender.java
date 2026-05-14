package com.codurance.dip;

public class ConsoleEmailSender implements EmailSender {
    public void send(Email email) {
        System.out.println(
            "To: " + email.getTo() +
            ", Subject: " + email.getSubject() +
            ", Message: " + email.getMessage()
        );
    }
}