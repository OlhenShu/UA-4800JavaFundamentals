package com.softserve.academy.module16.homework.task2;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Task2 {

    public static void main(String[] args) throws IOException {
        List<String> lines = Files.readAllLines(Path.of("./src/main/java/com/softserve/academy/module16/homework/task2/file1.txt"));

        try(BufferedWriter bw = new BufferedWriter(new FileWriter("./src/main/java/com/softserve/academy/module16/homework/task2/file2.txt"))) {

            for (String line : lines) {
                String privateLine = line;
                if (privateLine.matches("^\\s*public\\s+class.*")){
                    privateLine = privateLine.replaceFirst("public", "private");
                } else if (privateLine.matches("^\\s*public\\s+.*\\(.*\\).*")) {
                    privateLine = privateLine.replaceFirst("public", "private");
                }
                System.out.println(privateLine);
                bw.write(privateLine);
                bw.newLine();
            }
        } catch(IOException e) {
            e.printStackTrace();
        }

    }

}
