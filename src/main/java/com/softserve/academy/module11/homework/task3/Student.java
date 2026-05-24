package com.softserve.academy.module11.homework.task3;

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

public class Student {

    private String name;
    private int course;

    public Student(String name, int course) {
        this.name = name;
        this.course = course;
    }

    public static void printStudents(List<Student> students, int course) {
        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            Student student = iterator.next();
            if (Objects.equals(student.getCourse(), course)) {
                System.out.println(student);
            }
        }
    }

    public static Comparator<Student> sortByNameAsc() {
        return Comparator.comparing(Student::getName);
    }

    public static Comparator<Student> sortByCourseAsc() {
        return Comparator.comparing(Student::getCourse);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCourse() {
        return course;
    }

    public void setCourse(int course) {
        this.course = course;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Course: " + course;
    }
}
