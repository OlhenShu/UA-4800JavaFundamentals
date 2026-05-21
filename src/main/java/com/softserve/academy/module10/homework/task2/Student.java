package com.softserve.academy.module10.homework.task2;

import java.util.List;

public class Student {

    private String name;
    private String group;
    private int course;
    private List<Integer> grades;

    public Student() {}

    public Student(String name, String group, int course, List<Integer> grades) {
        this.name = name;
        this.group = group;
        this.course = course;
        this.grades = grades;
    }

    public void promote() {
        this.course++;
    }

    public static int averageGrade(Student student) {
        return student.getGrades().stream().reduce(0, Integer::sum) / student.getGrades().size();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGroup() {
        return group;
    }

    public void setGroup(String group) {
        this.group = group;
    }

    public int getCourse() {
        return course;
    }

    public void setCourse(int course) {
        this.course = course;
    }

    public List<Integer> getGrades() {
        return grades;
    }

    public void setGrades(List<Integer> grades) {
        this.grades = grades;
    }

    @Override
    public String toString() {
        return "Name: " + name +
                ", group: " + group +
                ", course: " + course +
                ", grades: " + grades;
    }
}
