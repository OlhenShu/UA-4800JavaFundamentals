package module7_Kateryna.practical_tasks.task_2;

public class Main {
    public static void main(String[] args) {
        Person[] persons = {
                new Teacher("Ann"),
                new Cleaner("Bob"),
                new Student("Charlie")
        };

        for (Person person : persons) {
            person.print();
            if (person instanceof Staff) {
                ((Staff) person).salary();
            }
        }
    }
}
