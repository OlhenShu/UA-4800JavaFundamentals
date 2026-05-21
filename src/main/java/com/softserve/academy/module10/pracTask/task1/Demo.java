package com.softserve.academy.module10.pracTask.task1;

import java.util.ArrayList;
import java.util.List;

public class Demo {

    public static void main(String[] args) {
        List<HeavyBox> heavyBoxes = new ArrayList<>(List.of(
                new HeavyBox("Books", 10),
                new HeavyBox("Clothes", 5),
                new HeavyBox("Dishes", 15)
        ));

        for (HeavyBox box : heavyBoxes) {
            System.out.println(box);
        }

        heavyBoxes.getFirst().setWeight(11);
        heavyBoxes.remove(1);

        System.out.println("-----------------------");
        for (HeavyBox box : heavyBoxes) {
            System.out.println(box);
        }

    }

}
