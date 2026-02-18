package com.maxlapushkin.loganalyzer.app;

import com.maxlapushkin.loganalyzer.io.ReportWriter;
import com.maxlapushkin.loganalyzer.model.LogEntry;
import com.maxlapushkin.loganalyzer.model.LogLevel;
import com.maxlapushkin.loganalyzer.service.LogParser;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;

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

        Map<LogLevel, Long> logMap = lines.stream()
                .map(parser::parse)
                .flatMap(Optional::stream)
                .collect(
                        groupingBy(
                                LogEntry::getLevel,
                                counting()
                        )
                );

        Path output = Path.of("report.txt");
        ReportWriter writer = new ReportWriter();
        try {
            writer.write(logMap, output);
            System.out.println("Report written to report.txt");
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }
}

