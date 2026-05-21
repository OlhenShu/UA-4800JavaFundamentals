package module7_Kateryna.homework_optional.task_1;

public abstract class Employee implements Comparable<Employee> {
    private String employeeId;
    private String name;

    public Employee(String employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    @Override
    public int compareTo(Employee other) {
        if (this instanceof Payment && other instanceof Payment) {
            double thisPay = ((Payment) this).calculatePay();
            double otherPay = ((Payment) other).calculatePay();
            return Double.compare(otherPay, thisPay);
        }
        return 0;
    }
}
