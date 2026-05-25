package com.softserve.academy.module12.pracTask;

import java.util.List;
import java.util.Scanner;

public class SubString {

    public static void main(String[] args) {
        System.out.println("Enter substring: ");
        Scanner sc = new Scanner(System.in);
        String str1 = sc.nextLine();
        System.out.println("Enter string: ");
        String str2 = sc.nextLine();
        System.out.println(isSubstring(str2, str1));
    }

    public static boolean isSubstring(String string, String substring) {
        List<String> list = List.of(string.split("[\\s\\W]+"));
        for(String s: list) {
            if(s.equalsIgnoreCase(substring))  {
                return true;
            }
        }
        return false;
    }

}
