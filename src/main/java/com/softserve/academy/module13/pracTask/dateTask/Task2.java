package com.softserve.academy.module13.pracTask.dateTask;

import java.time.LocalDate;

public class Task2 {

    public static void main(String[] args) {
        LocalDate localDate = LocalDate.now();
        LocalDate firstMonday = localDate.withDayOfMonth(1).with(java.time.temporal.TemporalAdjusters.nextOrSame(java.time.DayOfWeek.MONDAY));
        System.out.println("The first Monday of the current month is: " + firstMonday);
    }

}
