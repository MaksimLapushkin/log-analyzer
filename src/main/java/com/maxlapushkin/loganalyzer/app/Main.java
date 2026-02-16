package com.maxlapushkin.loganalyzer.app;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Path path = Path.of("src/main/resources/input.txt");
        try {
            List<String> file = Files.readAllLines(path, StandardCharsets.UTF_8);
            System.out.println(file.size());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
