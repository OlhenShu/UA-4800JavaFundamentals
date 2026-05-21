package com.softserve.academy.module10.homework.task1;

import java.util.*;
import java.util.stream.IntStream;

public class MyCollection {

    public static void main(String[] args) {
        List<Integer> myCollection = new ArrayList<>(new Random().ints(10, -100, 100).boxed().toList());
        System.out.println(myCollection);
        Collections.swap(myCollection,
                myCollection.indexOf(Collections.max(myCollection)),
                myCollection.indexOf(Collections.min(myCollection)));
        System.out.println("-----------------------------------------");
        System.out.println(myCollection);
        int index = myCollection.indexOf(myCollection.stream().filter(x -> x < 0).findFirst().orElseThrow());
        myCollection.add(index, new Random().nextInt(899) + 100);
        System.out.println("-----------------------------------------");
        System.out.println(myCollection);
        System.out.println("-----------------------------------------");
        System.out.println(zeroBetweenTwoDifSigns(myCollection));
        System.out.println("-----------------------------------------");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Input k: ");
        int k = Integer.parseInt(scanner.nextLine());
        List<Integer> list1 = myCollection.stream().limit(k).toList();
        System.out.println("list1 : " + list1);
        System.out.println("-----------------------------------------");
        List<Integer> list2 = myCollection.stream().skip(k).toList();
        System.out.println("list2 : " + list2);
        System.out.println("-----------------------------------------");
        IntStream.range(0, myCollection.size())
                .filter(i -> myCollection.get(i) % 2 == 0).reduce((a, b) -> b)
                .ifPresent(ind -> myCollection.remove((int)ind));
        System.out.println(myCollection);
        System.out.println("-----------------------------------------");
        int minInd = myCollection.indexOf(Collections.min(myCollection));
        if (minInd < myCollection.size() - 1) {
            myCollection.remove(minInd + 1);
        }
        System.out.println(myCollection);
   }

   public static List<Integer> zeroBetweenTwoDifSigns(List<Integer> list) {
       for (int i = 0; i < list.size() - 1; i++) {
           int a = list.get(i);
           int b = list.get(i + 1);
           if ((a < 0 && b >0) || (a > 0 && b < 0)) {
               list.add(i + 1, 0);
               i++;
           }
       }
       return list;
   }


}
