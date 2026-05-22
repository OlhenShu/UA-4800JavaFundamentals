package com.softserve.academy.module11.homework.task2;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class PersonMap {

    public static void main(String[] args) {

        Map<String, String> personMap = new HashMap<>();
        personMap.put("Hrushko", "Dmytro");
        personMap.put("Shevchenko", "Andrii");
        personMap.put("Andrienko", "Vasya");
        personMap.put("Surname", "Name");
        personMap.put("Surnema", "Nema");
        personMap.put("Surmane", "Mane");
        personMap.put("Surmena", "Mena");
        personMap.put("Someone", "Andrii");
        personMap.put("Petrenko", "Petro");
        personMap.put("Vasilenko", "Maria");
        System.out.println("Are there are duplicates: " + isAtLeastTwoPersonOneName(personMap));
        System.out.println("Remove name: ");
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        removeByName(personMap, name);
        personMap.forEach((key, val) -> System.out.println("Surname: " + key + ", name: " + val));

    }

    public static boolean isAtLeastTwoPersonOneName(Map<String, String> personMap) {
        return personMap.values().stream().distinct().count() < personMap.size();
    }

    public static void removeByName(Map<String, String> personMap, String name) {
        if(personMap.containsValue(name)) {
            personMap.values().removeIf((val -> val.equals(name)));
        }
    }

}
