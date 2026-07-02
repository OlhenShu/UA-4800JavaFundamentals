package module10_Kateryna.homework_optional.task1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class MyCollection {
    public static void main(String[] args) {
        List<Integer> myCollection = new ArrayList<>(new Random().ints(10, -150, 150).boxed().toList());
        System.out.println("Original collection: " + myCollection);

        System.out.println("-----------------");

        int minIndex = myCollection.indexOf(Collections.min(myCollection));
        int maxIndex = myCollection.indexOf(Collections.max(myCollection));
        Collections.swap(myCollection, minIndex, maxIndex);
        System.out.println("Swapped the maximum and minimum elements: " + myCollection);

        System.out.println("-----------------");

        Random random = new Random();
        int randomNumber = random.nextInt(899) + 100;
        System.out.println("Random number: " + randomNumber);
        for (int i = 0; i < myCollection.size(); i++) {
            if (myCollection.get(i) < 0) {
                myCollection.add(i, randomNumber);
                break;
            }
        }
        System.out.println("Inserted a random three-digit number before the first " +
                "negative element of the list: " + myCollection);

        System.out.println("-----------------");

        for (int i = 0; i < myCollection.size() - 1; i++) {
            int current = myCollection.get(i);
            int next = myCollection.get(i + 1);
            if ((current > 0 && next < 0) || (current < 0 && next > 0)) {
                myCollection.add(i + 1, 0);
                i++;
            }
        }
        System.out.println("Inserted a zero between all neighboring elements collection " +
                "with different signs: " + myCollection);

        System.out.println("-----------------");

        List<Integer> list1 = new ArrayList<>(myCollection.subList(0, 4));
        System.out.println("Copied the first k elements of the myCollection to the list1 in direct order: " + list1);
        List<Integer> list2 = new ArrayList<>(myCollection.subList(4, myCollection.size()));
        Collections.reverse(list2);
        System.out.println("Copied the rest k elements to the list2 in reverse order: " + list2);

        System.out.println("-----------------");

        boolean found = false;
        for (int i = myCollection.size() - 1; i >= 0; i--) {
            int element = myCollection.get(i);
            if (element % 2 == 0) {
                myCollection.remove(i);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Even number not found");
        } else {
            System.out.println("List with even element removed: " + myCollection);
        }

        System.out.println("-----------------");

        int minElement = Collections.min(myCollection);
        for (int i = 0; i < myCollection.size(); i++) {
            int element = myCollection.get(i);
            if (minElement == element) {
                myCollection.remove(i + 1);
                System.out.println("List with the element after the minimum element removed: " + myCollection);
                break;
            }
            if (minElement == myCollection.size() - 1) {
                System.out.println("The minimum element is the last one in the list. The list remains unchanged: " + myCollection);
                break;
            }
        }
    }
}
