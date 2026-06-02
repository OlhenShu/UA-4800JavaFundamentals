package module9_Kateryna.homework_optional.task1;

public class Main {
    public static void main(String[] args) {
        Student[] students = {
                new Student(new FullName("Ann", "Parkinson"), 22, 3),
                new Student(new FullName("John", "Redis"), 20, 1),
        };

        Student copyOfStudent1 = students[0].clone();
        copyOfStudent1.setCourse(4);

        for (Student student : students) {
            System.out.println(student.info());
            System.out.println(student.activity());
            System.out.println();
        }

        System.out.println("Original student: " + students[0].info());
        System.out.println("Copy of student after change: " + copyOfStudent1.info());
    }
}
