package com.softserve.academy.module10.pracTask.task2;

import java.util.*;

public class RemoverDublicate {

    public static void main(String[] args) {
        String str = null;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string: ");
        str = sc.nextLine();
        System.out.println("String without duplicates: " + removeDuplicates(str));
    }

    public static String removeDuplicates(String str) {
        Set<String> set = new HashSet<>(Arrays.stream(str.split(", ")).toList());
        return set.toString();

    }

}
