package com.softserve.academy.module13.pracTask;

import java.util.ArrayList;
import java.util.List;

public class SortStrings {

    public static void main(String[] args) {
        List<String>  list = new ArrayList<>(List.of("John", "Apple", "banana", "Withering", "icore", "Salamander"));
        list.sort(String::compareToIgnoreCase);
        System.out.println("Sorted list of strings: " + list);
    }

}
