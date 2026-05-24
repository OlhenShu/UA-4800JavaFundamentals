package com.softserve.academy.module10.homework.task2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Demo {

    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();

        students.add(new Student("Dmytro", "123", 1, Arrays.asList(4, 5, 4)));
        students.add(new Student("Valera", "234", 2, Arrays.asList(2, 2, 3)));
        students.add(new Student("Vasya", "345", 2, Arrays.asList(3, 3, 3)));
        students.add(new Student("Petya", "456", 1, Arrays.asList(4, 4, 4)));

        students.forEach(System.out::println);
        StudentUtils.processStudents(students);
        System.out.println("------------------------------------------------------");
        students.forEach(System.out::println);
        System.out.println("------------------------------------------------------");
        StudentUtils.printStudents(students, 2);
    }

}
