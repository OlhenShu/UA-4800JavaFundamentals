package module7_Kateryna.homework_optional.task_1;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Employee[] employees = {
                new SalariedEmployee("EMP-001", "Alice",
                        "543-12-3356", 10000),
                new ContractEmployee("EMP-002", "Bob",
                        "22-3468798", 80, 160),
                new SalariedEmployee("EMP-003", "Charlie",
                        "562-22-3654", 12000),
                new ContractEmployee("EMP-004", "Diana",
                        "33-9876543", 75, 120)
        };

        Arrays.sort(employees);

        for (Employee employee : employees) {
            System.out.println(employee.getName() + " (ID: " + employee.getEmployeeId()
                    + "; " + "Monthly Payment: $" + ((Payment) employee).calculatePay() + ")");
        }
    }
}
