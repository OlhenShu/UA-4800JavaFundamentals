package module7_Kateryna.practical_tasks.task_2;

public class Student extends Person {
    private static final String TYPE_PERSON = "student";

    public Student(String name) {
        super(name);
        System.out.println("It's a " + TYPE_PERSON);
    }

    @Override
    public void print() {
        super.print();
        System.out.println("I'm a " + TYPE_PERSON);
    }
}
