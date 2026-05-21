package module7_Kateryna.homework_optional.task_1;

public class ContractEmployee extends Employee implements Payment {
    private String federalTaxIdMember;
    private double hourlyRate;
    private int numberOfHoursWorked;

    public ContractEmployee(String employeeId, String name, String federalTaxIdMember,
                            double hourlyRate, int numberOfHoursWorked) {
        super(employeeId, name);
        this.federalTaxIdMember = federalTaxIdMember;
        this.hourlyRate = hourlyRate;
        this.numberOfHoursWorked = numberOfHoursWorked;
    }

    @Override
    public double calculatePay() {
        return hourlyRate * numberOfHoursWorked;
    }
}
