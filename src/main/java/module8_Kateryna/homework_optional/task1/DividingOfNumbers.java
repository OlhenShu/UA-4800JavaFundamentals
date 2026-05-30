package module8_Kateryna.homework_optional.task1;

public class DividingOfNumbers {
    private double number1;
    private double number2;

    public DividingOfNumbers(double number1, double number2) {
        this.number1 = number1;
        this.number2 = number2;
    }

    public double div() {
        if (number2 == 0) {
            throw new ArithmeticException("Division by zero is not allowed.");
        }
        return number1 / number2;
    }
}
