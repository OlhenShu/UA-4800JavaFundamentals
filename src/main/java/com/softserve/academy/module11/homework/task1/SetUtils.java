package com.softserve.academy.module11.homework.task1;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class SetUtils {

    public static void main(String[] args) {

        Set<Integer> set1 = new HashSet<>(Arrays.asList(1,2,3,4));
        Set<Integer> set2 = new HashSet<>(Arrays.asList(3,4,5,6));

        System.out.println("Union: " + union(set1, set2));
        System.out.println("-------------------------");
        System.out.println("Intersection: " + intersection(set1, set2));

    }

    public static Set<Integer> union(Set<Integer> set1, Set<Integer> set2) {
        Set<Integer> union = new HashSet<>(set1);
        union.addAll(set2);
        return union;
    }
    public static Set<Integer> intersection(Set<Integer> set1, Set<Integer> set2) {
        Set<Integer> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);
        return intersection;
    }

}
