package com.softserve.academy.module13.homework;

import java.time.LocalDate;

public class DaysAfterTime {

    public static void main(String[] args) {
        LocalDate bd = LocalDate.of(2002, 6, 10);
        printDates(bd);
    }

    public static void printDates(LocalDate date) {
        System.out.println("Date: " + date);
        System.out.println("Day of the week: " + date.getDayOfWeek());

        LocalDate plus6 = date.plusMonths(6);
        System.out.println("Date of the week after 6 months: " + plus6.getDayOfWeek());

        LocalDate plus12 = date.plusMonths(12);
        System.out.println("Date of the week after 12 months: " + plus12.getDayOfWeek());
    }

}
