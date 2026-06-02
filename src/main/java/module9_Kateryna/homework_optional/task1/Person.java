package module9_Kateryna.homework_optional.task1;

public abstract class Person {
    private FullName fullName;
    private int age;

    public Person(FullName fullName, int age) {
        this.fullName = fullName;
        this.age = age;
    }

    public String info() {
        return "FirstName: " + fullName.getFirstName() + ", LastName: " + fullName.getLastName() + ", Age: " + age;
    }

    public abstract String activity();
}
