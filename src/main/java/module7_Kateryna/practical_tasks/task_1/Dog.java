package module7_Kateryna.practical_tasks.task_1;

public class Dog implements Animal {
    @Override
    public void voice() {
        System.out.println("Woof!");
    }

    @Override
    public void feed() {
        System.out.println("Dog is eating");
    }
}
