package com.maxlapushkin.loganalyzer.io;

import com.maxlapushkin.loganalyzer.model.LogLevel;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public class ReportWriter {

    Map<LogLevel, Long> stats;
    Path outputPath;

    public void write(Map<LogLevel, Long> stats, Path outputPath) throws IOException {

        long total =0;
        for (Long value: stats.values()){
            total+=value;
        }

        StringBuilder fileOutput = new StringBuilder();
        fileOutput.append("Log Analyzer Report\n");
        fileOutput.append("INFO: ").append(stats.getOrDefault(LogLevel.INFO,0L)).append("\n");
        fileOutput.append("WARN: ").append(stats.getOrDefault(LogLevel.WARN,0L)).append("\n");
        fileOutput.append("ERROR: ").append(stats.getOrDefault(LogLevel.ERROR,0L)).append("\n");
        fileOutput.append("TOTAL: ").append(total).append("\n");
        Files.writeString(outputPath, fileOutput.toString(), StandardCharsets.UTF_8);

    }
}
