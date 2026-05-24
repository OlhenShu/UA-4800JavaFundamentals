package com.softserve.academy.module11.homework.task3;

import java.util.ArrayList;
import java.util.List;

public class Demo {

    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Jack", 1));
        students.add(new Student("Dmytro", 2));
        students.add(new Student("Maria", 2));
        students.add(new Student("Bohdan", 1));
        students.add(new Student("Phill", 4));
        students.forEach(System.out::println);
        System.out.println("--------------------------");
        students.stream().sorted(Student.sortByNameAsc()).forEach(System.out::println);
        System.out.println("--------------------------");
        students.stream().sorted(Student.sortByCourseAsc()).forEach(System.out::println);
        System.out.println("--------------------------");
        Student.printStudents(students, 2);
    }

}
