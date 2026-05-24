package com.softserve.academy.module10.pracTask.task3;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.stream.IntStream;

public class MyCollection {

    public static void main(String[] args) {
        List<Integer> myCollection = new ArrayList<>(new Random().ints(10, 0, 100).boxed().toList());
        System.out.println(myCollection);
        System.out.println("-----------------------------------------");
        List<Integer> newCollection = IntStream.range(0, myCollection.size())
                        .filter(i -> myCollection.get(i) > 5).boxed().toList();
        System.out.println(newCollection);
        System.out.println("-----------------------------------------");
        System.out.println(myCollection.stream().filter(x -> x < 20).toList());
        myCollection.add(2, 1);
        myCollection.add(8, -3);
        myCollection.add(5, -4);
        for (int i = 0; i < myCollection.size(); i++){
            System.out.println("position - " + i + ", value of element - " + myCollection.get(i));
        }
        System.out.println("-----------------------------------------");
        System.out.println(myCollection.stream().sorted().toList());
    }

}
