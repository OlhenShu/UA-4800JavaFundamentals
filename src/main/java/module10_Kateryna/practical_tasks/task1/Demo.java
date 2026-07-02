package module10_Kateryna.practical_tasks.task1;

import java.util.ArrayList;
import java.util.List;

public class Demo {
    public static void main(String[] args) {
        List<HeavyBox> heavyBoxes = new ArrayList<>(List.of(
                new HeavyBox(35, "apples"),
                new HeavyBox(20, "oranges"),
                new HeavyBox(50, "bananas")));

        System.out.println("Before modifications: ");
        for (HeavyBox box : heavyBoxes) {
            System.out.println("Weight: " + box.getWeight() + ", Content: " + box.getContent());
        }

        heavyBoxes.getFirst().setWeight(1);
        heavyBoxes.removeLast();

        System.out.println("\nAfter modifications: ");
        for (HeavyBox box : heavyBoxes) {
            System.out.println("Weight: " + box.getWeight() + ", Content: " + box.getContent());
        }

        heavyBoxes.clear();

        System.out.println("\nAfter clearing the list: ");
        System.out.println(heavyBoxes);
    }
}
