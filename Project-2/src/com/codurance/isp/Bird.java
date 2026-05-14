package com.codurance.isp;

public class Bird implements Flyable, RunnableAnimal {

    public void run() {
        System.out.println("Bird is running");
    }

    public void fly() {
        System.out.println("Bird is flying");
    }
}