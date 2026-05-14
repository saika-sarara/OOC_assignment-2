package com.codurance.isp;

public class Dog implements RunnableAnimal, Barkable {

    public void run() {
        System.out.println("Dog is running");
    }

    public void bark() {
        System.out.println("Dog is barking");
    }
}
