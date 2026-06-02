package module9_Kateryna.practical_tasks.task1;

public class Main {
    public static void main(String[] args) {
        Department department = new Department("Finance",
                new Department.Address("Dnipro", "Yavornytskogo", 5));
        Department copyOfDepartment = department.clone();

        System.out.println("Original department: " + department);
        System.out.println("Copy of department: " + copyOfDepartment);

        copyOfDepartment.getAddress().setCity("Kyiv");

        System.out.println("Original department: " + department);
        System.out.println("Copy of department after change: " + copyOfDepartment);
    }
}
