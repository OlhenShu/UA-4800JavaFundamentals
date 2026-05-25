package com.softserve.academy.module12.homework;

import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class GreetingOperator {
    private static final String FULL_NAME = "^[A-Z][a-z]+\\s[A-Z][a-z\\-]+$";
    private static final String[] GREETINGS = {"Hello, %s!",
            "Nice to meet you, %s!",
            "Hey, %s",
            "Whats up, %s",
            "Welcome aboard, %s"};

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String fullName = null;
        do {
            System.out.println("Input first name and last name: ");
            fullName = input.nextLine();
            if (fullName == null || fullName.isEmpty() || !isValid(fullName)) {
                System.out.println("Invalid input");
            }
        } while (!isValid(fullName));

        int randomIndex = (int)(Math.random() * GREETINGS.length);
        System.out.printf(GREETINGS[randomIndex], List.of(fullName.split(" ")).getFirst());

    }

    public static boolean isValid(String name) {
        Pattern pattern = Pattern.compile(FULL_NAME);
        Matcher matcher = pattern.matcher(name);
        return matcher.find();
    }

}
