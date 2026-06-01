package com.softserve.academy.module14.pracTask;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Task1 {

    public static void main(String[] args) {
        List<String> list = new ArrayList<>(Arrays.asList("bla", "", "simp", "", "second",
                "third", "third", "sec", "blablabla"));
        System.out.println("Number of empty strings -> " + countEmptyStrings(list));
        removeEmptyStrings(list);
        System.out.println("List after removing all empty strings -> " + list);
        System.out.println("All strings in uppercase and joint with coma -> " + allUpperCaseAndJoin(list));
    }

    public static long countEmptyStrings(List<String> list){
        return list.stream().filter(String::isEmpty).count();
    }
    public static void removeEmptyStrings(List<String> list){
        System.out.println("asd");
        list.removeIf(String::isEmpty);
    }
    public static String allUpperCaseAndJoin(List<String> list){
        return String.join(", ", list).toUpperCase();
    }

}
