package com.softserve.academy.module15.pracTask;

public class Task2 {

    public static void main(String[] args) {
        for (int i = 1; i < 5; i++) {
            printWithInterval2sec();
            printWithInterval3sec();
        }
        System.out.println("My name is Dima");
    }

    public static void printWithInterval2sec() {
        System.out.println("Hello, world");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static void printWithInterval3sec() {
        System.out.println("Peace in the peace");
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}
