package module10_Kateryna.homework_optional.task2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();

        students.add(new Student("Kate", "B4", 3, Arrays.asList(4, 5, 3)));
        students.add(new Student("Leo", "A1", 1, Arrays.asList(5, 2, 3)));
        students.add(new Student("Nina", "B4", 3, Arrays.asList(1, 5, 4)));
        students.add(new Student("Serhii", "C3", 2, Arrays.asList(4, 4, 3)));
        students.add(new Student("Ann", "G5", 4, Arrays.asList(3, 1, 5)));

        System.out.println("Students before processing:");
        students.forEach(System.out::println);

        StudentOpportunities.processStudents(students);
        System.out.println("\nStudents after processing:");
        students.forEach(System.out::println);

        System.out.println("\nStudents in course 3:");
        StudentOpportunities.printStudents(students, 3);
    }
}
