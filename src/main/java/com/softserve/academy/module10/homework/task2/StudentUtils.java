package com.softserve.academy.module10.homework.task2;

import java.util.Iterator;
import java.util.List;

public class StudentUtils {

    public static void processStudents(List<Student> students) {
        Iterator<Student> it = students.iterator();
        while (it.hasNext()) {
            Student student = it.next();
            if(Student.averageGrade(student) < 3) {
                it.remove();
            } else {
                student.promote();
            }
        }
    }

    public static void printStudents(List<Student> students, int course) {
        for (Student student: students) {
            if (student.getCourse() == course)
                System.out.println(student.getName());
        }
    }

}
