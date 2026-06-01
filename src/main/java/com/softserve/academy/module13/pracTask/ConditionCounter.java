package com.softserve.academy.module13.pracTask;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class ConditionCounter {

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(14, 22, 31, 54, 15, 26, 12, 3, 94, 1));
        System.out.println("Count of even numbers: " + counter(list, x -> x % 2 == 0));
        System.out.println("Count of odd numbers: " + counter(list, x -> x % 2 != 0));
        System.out.println("Count of numbers greater than 5: " + counter(list, integer -> integer > 5));
    }

    public static int counter(List<Integer> list, Predicate<Integer> predicate) {
        int count = 0;
        for (Integer integer : list) {
            if (predicate.test(integer)) {
                count++;
            }
        }
        return count;
    }
}
