package com.softserve.academy.module11.pracTask;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Task1 {

    public static void main(String[] args) {
        Map<Integer, String> employeeMap = new HashMap<>();
        employeeMap.put(1, "Dima");
        employeeMap.put(2, "Petya");
        employeeMap.put(3, "Max");
        employeeMap.put(4, "Nadya");
        employeeMap.put(5, "Valera");
        employeeMap.put(6, "Ilya");
        employeeMap.put(7, "Max");
        employeeMap.forEach((key, val) -> System.out.println(key + ": " + val));
        System.out.println("Enter ID: ");
        Scanner scanner = new Scanner(System.in);
        int key = Integer.parseInt(scanner.nextLine());
        System.out.println(employeeMap.getOrDefault(key, "There is no such key"));
        System.out.println("Enter name: ");
        String value = scanner.nextLine();
        if (employeeMap.containsValue(value)) {
            System.out.println(employeeMap.entrySet().stream()
                    .filter(x -> Objects.equals(x.getValue(), value))
                    .map(Map.Entry::getKey).collect(Collectors.toSet()));
        }
    }

}
