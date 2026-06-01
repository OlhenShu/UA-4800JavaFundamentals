package com.softserve.academy.module13.homework;

import java.time.LocalDate;

public class LeapYear {

    public static void main(String[] args) {
        String year1 = "2020-01-01";
        String year2 = "2021-01-01";
        String year3 = "2024-01-01";

        System.out.println(year1 + " is a leap year: " + isLeapYear(year1));
        System.out.println(year2 + " is a leap year: " + isLeapYear(year2));
        System.out.println(year3 + " is a leap year: " + isLeapYear(year3));
    }

    public static boolean isLeapYear(String year) {
        return LocalDate.parse(year).isLeapYear();
    }

}
