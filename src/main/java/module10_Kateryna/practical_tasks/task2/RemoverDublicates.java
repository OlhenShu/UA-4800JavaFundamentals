package module10_Kateryna.practical_tasks.task2;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class RemoverDublicates {
    public static void main(String[] args) {
        String numbers = "4, 6, 57, 3, 6, 7, 2, 5, 8, 67, 7";
        String[] result = numbers.split(", ");
        Set<String> uniqueNumbers = new LinkedHashSet<>(Arrays.asList(result));
        System.out.println("Unique numbers: " + uniqueNumbers);
    }
}
