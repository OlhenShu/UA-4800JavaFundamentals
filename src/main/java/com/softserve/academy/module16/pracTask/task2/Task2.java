package com.softserve.academy.module16.pracTask.task2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Task2 {

    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("./src/main/java/com/softserve/academy/module16/pracTask/task2/mytext.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                list.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        printAllWordsStartingVowel(list);
        printHardLogic(list);
    }

    public static void printAllWordsStartingVowel(List<String> list) {
        for (String line : list) {
            String[] words = line.split("[\\s+\\W*]");
            for (String word : words) {
                if (word.matches("^[aeiouAEIOU].*")) {
                    System.out.println(word);
                }
            }
        }
    }

    public static void printHardLogic(List<String> list) {
        for (String s : list) {
            String[] words = s.split("[\\s+\\W*]");
            for (int j = 0; j < words.length - 1; j++) {
                if (!words[j].isEmpty() && !words[j+1].isEmpty()) {
                    if (words[j].substring(words[j].length() - 1).equalsIgnoreCase(words[j + 1].substring(0, 1))) {
                        System.out.println(words[j] + " " + words[j + 1]);
                    }
                }
            }
        }

    }

}
