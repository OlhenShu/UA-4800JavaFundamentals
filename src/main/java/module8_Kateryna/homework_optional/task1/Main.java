package module8_Kateryna.homework_optional.task1;

import java.util.Scanner;

public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            try {
                System.out.print("Enter the first number: ");
                double number1 = Double.parseDouble(SCANNER.nextLine());
                System.out.print("Enter the second number: ");
                double number2 = Double.parseDouble(SCANNER.nextLine());
                DividingOfNumbers dividing = new DividingOfNumbers(number1, number2);
                System.out.println("Result of division: " + dividing.div());
                break;
            } catch (ArithmeticException e) {
                System.out.println(e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter valid number.");
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }
        }
    }
}

