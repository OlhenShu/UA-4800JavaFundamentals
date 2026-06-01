package com.softserve.academy.module13.pracTask.dateTask;

import java.time.LocalDate;
import java.time.DayOfWeek;

public class Task1 {

    public static void main(String[] args) {
        LocalDate localDate = LocalDate.now();
        DayOfWeek dayOfWeek = localDate.getDayOfWeek();
        System.out.println("Today is " + dayOfWeek);
    }

}
