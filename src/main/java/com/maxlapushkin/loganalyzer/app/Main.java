package com.maxlapushkin.loganalyzer.app;

import com.maxlapushkin.loganalyzer.service.LogParser;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

public class Main {

    public static void main(String[] args) {

        Path path = Path.of("src/main/resources/input.txt");

        List<String> lines;

        try {
            lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }

        LogParser parser = new LogParser();

        long validLogsCount = lines.stream()
                .map(parser::parse)
                .flatMap(Optional::stream)
                .count();

        System.out.println(validLogsCount);
    }
}

