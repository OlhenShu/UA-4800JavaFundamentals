package com.softserve.academy.module12.homework;

import java.util.Scanner;

public class SpaceDeleter {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a sentence: ");
        String sentence = input.nextLine();
        System.out.println("Sentence without extra spaces: " + removeExtraSpaces(sentence));
    }

    public static String removeExtraSpaces(String str) {
        return str.replaceAll("\\s+", " ");
    }

}
