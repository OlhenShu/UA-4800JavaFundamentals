package com.softserve.academy.module11.pracTask;

import java.util.*;
import java.util.stream.Collectors;

public class Task2 {

    public static void main(String[] args) {

        Map<Integer, Employee> map = new HashMap<>();
        addEmployee(map, new Employee(3, "Dima", "Developer", 1500, "2002"));
        addEmployee(map, new Employee(2, "Vasya", "Manager", 3500, "1993"));
        addEmployee(map, new Employee(6, "Valera", "HR", 2500, "2003"));
        addEmployee(map, new Employee(4, "Dima", "CEO", 7500, "1997"));
        addEmployee(map, new Employee(1, "Nadya", "Developer", 1500, "2001"));
        map.forEach((key, val) -> System.out.println("Key: " + key + ", value: " + val));

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter ID employee to edit info: ");
        int id = Integer.parseInt(scanner.nextLine());
        if (map.containsKey(id)) {
            Employee employee = map.get(id);
            System.out.println("Enter name: ");
            employee.setName(scanner.nextLine());
            System.out.println("Enter position: ");
            employee.setPosition(scanner.nextLine());
            System.out.println("Enter salary: ");
            employee.setSalary(Double.parseDouble(scanner.nextLine()));
            System.out.println("Enter year: ");
            employee.setYear(scanner.nextLine());
            System.out.println("-------------------------------------------------------------");
            map.forEach((key, val) -> System.out.println("Key: " + key + ", value: " + val));
        } else {
            System.out.println("ID does not exist");
        }
        System.out.println("Which sorting method would you like to use:\n" +
                "1. Sort by ID\n" +
                "2. Sort by name\n" +
                "3. Sort by position");
        int sortType = Integer.parseInt(scanner.nextLine());
        switch (sortType) {
            case 1 -> sortById(map);
            case 2 -> sortByName(map);
            case 3 -> sortByPosition(map);
        }

    }

    public static void addEmployee(Map<Integer, Employee> map, Employee employee) {
        boolean isDuplicate = map.values().stream().anyMatch(val -> val.getName().equalsIgnoreCase(employee.getName()));
        if (isDuplicate) {
            System.out.println("Duplicate name found: " + employee.getName());
        } else {
            map.put(employee.getId(), employee);
        }
    }

    public static void sortById(Map<Integer, Employee> employeeMap) {
        employeeMap.values().stream().sorted(Comparator.comparing(Employee::getId)).forEach(System.out::println);
    }

    public static void sortByName(Map<Integer, Employee> employeeMap) {
        employeeMap.values().stream().sorted(Comparator.comparing(Employee::getName)).forEach(System.out::println);
    }

    public static void sortByPosition(Map<Integer, Employee> employeeMap) {
        employeeMap.values().stream().sorted(Comparator.comparing(Employee::getPosition)).forEach(System.out::println);
    }

}
