package com.softserve.academy.module14.homework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class EmployeeDemo {

    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>(List.of(
                new Employee("Sam"),
                new Employee("Bob"),
                new Employee("Din"),
                new Employee("Bob")
        ));
        Optional<String> name = Employee.mostPopularName(employees.stream());
        System.out.println(name);
    }

}
