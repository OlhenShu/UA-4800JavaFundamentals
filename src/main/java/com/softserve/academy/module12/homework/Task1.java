package com.softserve.academy.module12.homework;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Task1 {

    public static void main(String[] args) {
        System.out.println("Enter sentence: ");
        Scanner sc = new Scanner(System.in);
        String sentence = sc.nextLine();
        String longestWord = longestWord(sentence);
        System.out.println("Longest word: " + longestWord);
        System.out.println("Number of letters in the longest word: " + countLettersOfLongestWord(longestWord));
        System.out.println("Sentence with reversed second word: " + secondWordReversed(sentence));
    }

    public static String longestWord(String sentence) {
        List<String> list = List.of(sentence.split("\\W*\\s"));
        return list.stream().reduce((s1, s2) -> s1.length() > s2.length() ? s1 : s2).orElse("");
    }

    public static long countLettersOfLongestWord(String longestWord) {
        return longestWord.chars().filter(Character::isLetter).count();
    }

    public static String secondWordReversed(String sentence) {
        List<String> list = new ArrayList<>(List.of(sentence.split("\\W*\\s")));
            list.set(1, list.get(1).replace(new StringBuilder(list.get(1)), new StringBuilder(list.get(1)).reverse().toString()));
            return String.join(" ", list);
    }

}
