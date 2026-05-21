package module7_Kateryna.practical_tasks.task_2;

public class Cleaner extends Staff {
    private static final String TYPE_PERSON = "cleaner";

    public Cleaner(String name) {
        super(name);
        System.out.println("It's a " + TYPE_PERSON);
    }

    @Override
    public void print() {
        super.print();
        System.out.println("I'm a " + TYPE_PERSON);
    }

    @Override
    public void salary() {
        System.out.println("My salary is 800$");
    }
}
