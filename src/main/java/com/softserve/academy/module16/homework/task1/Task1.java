package com.softserve.academy.module16.homework.task1;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Task1 {

    public static void main(String[] args) throws IOException {
        List<String> list = Files.readAllLines(Path.of("./src/main/java/com/softserve/academy/module16/homework/task1/file1.txt"));
        int maxLength = list.stream().mapToInt(String::length).max().orElse(0);
        BufferedWriter bw = new BufferedWriter(new FileWriter("./src/main/java/com/softserve/academy/module16/homework/task1/file2.txt"));
        bw.write("Total lines: " + list.size());
        bw.newLine();
        bw.write("Longest line length: " + maxLength);
        bw.newLine();
        bw.write("Name: Dima, Birthday: 10.06.2002");
        bw.close();
    }

}
