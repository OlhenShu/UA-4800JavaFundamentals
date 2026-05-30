package module8_Kateryna.practical_tasks.task1;

import java.util.Scanner;

public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            try {
                int a = PositiveValues.inputPositiveValues(SCANNER,"Enter the length of the rectangle: ");
                int b = PositiveValues.inputPositiveValues(SCANNER,"Enter the width of the rectangle: ");

                int rectangleArea = RectangleArea.squareRectangle(a, b);
                System.out.println("The area of the rectangle is: " + rectangleArea);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
