package module10_Kateryna.practical_tasks.task3;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MyCollection {
    public static void main(String[] args) {
        List<Integer> myCollection = new ArrayList<>(new Random().ints(10, -5, 40).boxed().toList());
        System.out.println(myCollection);

        List<Integer> newCollection = new ArrayList<>();
        for (int i = 0; i < myCollection.size(); i++) {
            if (myCollection.get(i) > 5) {
                newCollection.add(i);
            }
        }
        System.out.println(newCollection);

        myCollection.removeIf(element -> element > 20);
        System.out.println(myCollection);

        myCollection.add(2, 1);
        myCollection.add(8, -3);
        myCollection.add(5, -4);
        for (int i = 0; i < myCollection.size(); i++) {
            System.out.println("position - " + i + ", value of element - " + myCollection.get(i));
        }

        myCollection.sort(null);
        System.out.println(myCollection);
    }
}
