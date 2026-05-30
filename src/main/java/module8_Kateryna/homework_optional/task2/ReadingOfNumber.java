package module8_Kateryna.homework_optional.task2;

import java.util.Scanner;

public class ReadingOfNumber {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static int readNumber(int start, int end) throws Exception {
        System.out.printf("Enter a number between [%d...%d]: ", start, end);
        try {
            int number = Integer.parseInt(SCANNER.nextLine());
            if (number < start || number > end) {
                throw new IllegalArgumentException("Number must be between " + start + " and " + end);
            }
            return number;
        } catch (NumberFormatException e) {
            throw new Exception("Invalid input. Please enter a valid integer.");
        }
    }
}
