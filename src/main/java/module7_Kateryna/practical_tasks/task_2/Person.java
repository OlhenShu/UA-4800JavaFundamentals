package module7_Kateryna.practical_tasks.task_2;

public abstract class Person {
    private String name;

    public Person(String name) {
        this.name = name;
    }

    public void print() {
        System.out.println("My name is " + name);
    }
}
