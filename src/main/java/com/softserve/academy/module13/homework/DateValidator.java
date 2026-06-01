package com.softserve.academy.module13.homework;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class DateValidator {

    public static void main(String[] args) {
        String date1 = "02.29.20";
        String date2 = "04.31.2021";
        String date3 = "15.05.22";

        System.out.println(date1 + " is valid: " + isValid(date1));
        System.out.println(date2 + " is valid: " + isValid(date2));
        System.out.println(date3 + " is valid: " + isValid(date3));
    }

    public static boolean isValid(String date) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM.dd.yy");
        try {
            LocalDate localDate = LocalDate.parse(date, formatter);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }

    }

}
