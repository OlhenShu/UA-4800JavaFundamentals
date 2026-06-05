package com.softserve.academy.module16.pracTask.task1;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Task1 {

    public static void main(String[] args) {
        List<String> list = new ArrayList<String>();

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader("./src/main/java/com/softserve/academy/module16/pracTask/task1/mytext.txt"))) {
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                list.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        countCharsInLine(list);
        System.out.println("Max chars in line: " + maxCharsInLine(list));
        System.out.println("Min chars in line: " + minCharsInLine(list));
        lineConsistWordVar(list);

    }

    public static void countCharsInLine(List<String> lines) {
        for (int i = 0; i < lines.size(); i++) {
            System.out.println("Line " + (i + 1) + " has " + lines.get(i).length() + " chars");
        }
    }

    public static long maxCharsInLine(List<String> lines) {
        return lines.stream()
                .mapToInt(String::length)
                .max()
                .orElse(0);
    }

    public static long minCharsInLine(List<String> lines) {
        return lines.stream()
                .mapToInt(String::length)
                .min()
                .orElse(0);
    }

    public static void lineConsistWordVar(List<String> lines) {
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            if (line.contains("var")) {
                System.out.println("Line " + (i + 1) + " contains 'var'");
            }
        }
    }

}
