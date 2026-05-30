package module8_Kateryna.practical_tasks.task1;

import java.util.Scanner;

public class PositiveValues {
    static int inputPositiveValues(Scanner scanner, String prompt) {
        int result;
        while (true) {
            try {
                System.out.print(prompt);
                result = Integer.parseInt(scanner.nextLine());
                if (result <= 0) {
                    throw new IllegalArgumentException("The value should be positive");
                }
                return result;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
