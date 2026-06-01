package com.softserve.academy.module14.homework;

import java.util.Collections;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Employee {

    private String name;

    public Employee(String name) {
        this.name = name;
    }

    static Optional<String> mostPopularName(Stream<Employee> employees) {

        return employees.collect(Collectors.groupingBy(Employee::getName, Collectors.counting()))
                .entrySet().stream().max(Map.Entry.comparingByValue()).map(Map.Entry::getKey);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Name: " + name;
    }
}
