package com.softserve.academy.module12.pracTask;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class NameUtil {

    public static void main(String[] args) {
        System.out.println("Enter last name, first name and  middle name: ");
        Scanner sc = new Scanner(System.in);
        String str1 = sc.nextLine();
        List<String> list = List.of(str1.split(" "));
        System.out.println("Name and initials: " + getNameAndInitials(list));
        System.out.println("Name: " + getName(list));
        System.out.println("Full name: " + getFullName(list));
    }

    public static String getNameAndInitials(List<String> list) {
        return list.get(0) + " " + list.get(1).substring(0, 1).toUpperCase() + "." + list.get(2).substring(0, 1).toUpperCase() + ".";
    }

    public static String getName(List<String> list) {
        return list.getFirst();
    }

    public static String getFullName(List<String> list) {
        return list.get(1) + " " + list.get(2) + " " + list.get(0);
    }

}
