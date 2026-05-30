package module8_Kateryna.practical_tasks.task1;

public class RectangleArea {
    static int squareRectangle(int a, int b) {
        if (a < 0 || b < 0) {
            throw new IllegalArgumentException("The side of the rectangle cannot be negative");
        }
        return a * b;
    }
}
