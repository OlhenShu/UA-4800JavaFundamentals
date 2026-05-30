package module8_Kateryna.practical_tasks.task2;

import static module8_Kateryna.practical_tasks.task2.Color.*;
import static module8_Kateryna.practical_tasks.task2.Type.*;

public class Main {
    public static void main(String[] args) {
        Plant[] plants = {
                new Plant(79, GREEN, TREE),
                new Plant(64, YELLOW, null),
                new Plant(150, null, SHRUB),
                new Plant(18, RED, VINE),
                new Plant(-3, GREEN, GRASS),
        };

        for (Plant plant : plants) {
            try {
                plant.validateSize();
                plant.validateColor();
                plant.validateType();
                System.out.println(plant);
            } catch (SizeException | ColorException | TypeException | NullPointerException e) {
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }
        }
    }
}
