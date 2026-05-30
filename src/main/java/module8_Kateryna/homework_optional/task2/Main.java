package module8_Kateryna.homework_optional.task2;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int startNumber = 2;
        int endNumber = 99;
        int countNumber = 10;
        int countEntered = 0;
        int[] numbers = new int[countNumber];

        for (int i = 0; i < countNumber; i++) {
            if (startNumber > endNumber) {
                System.out.println("You have reached the range limit. Start number must be less than end number.");
                break;
            }
            while (true) {
                try {
                    int number = ReadingOfNumber.readNumber(startNumber, endNumber);
                    numbers[i] = number;
                    startNumber = number + 1;
                    countEntered++;
                    break;
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
            }
        }

        int[] result = Arrays.copyOf(numbers, countEntered);
        System.out.println("You entered the following numbers in ascending order:");
        System.out.println(Arrays.toString(result));
    }
}
