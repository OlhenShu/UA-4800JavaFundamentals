package com.softserve.academy.module12.homework;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DollarOutputer {
    private static final String DOLLAR_CURRENCY = "\\$[0-9]+\\.[0-9]{2}";

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a sentence: ");
        String sentence = input.nextLine();
        System.out.println("All dollar currencies in sentence: " + findDollars(sentence));
    }

    public static List<String> findDollars(String sentence) {
        Pattern pattern = Pattern.compile(DOLLAR_CURRENCY);
        Matcher matcher = pattern.matcher(sentence);
        List<String> list = new ArrayList<>();
        while (matcher.find()) {
            list.add(matcher.group());
        }
        return list;
    }

}
