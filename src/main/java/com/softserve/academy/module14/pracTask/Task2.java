package com.softserve.academy.module14.pracTask;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Task2 {

    public static void main(String[] args) {
        List<Integer> primes = Arrays.asList(2, 3, 5, 7, 11, 13, 17, 19, 23, 29);
        System.out.println("Count -> " + primes.size());
        System.out.println("Min -> " + primes.stream().min(Integer::compare).get());
        System.out.println("Max -> " + primes.stream().max(Integer::compare).get());
        System.out.println("Sum -> " + primes.stream().mapToInt(Integer::intValue).sum());
    }

}
