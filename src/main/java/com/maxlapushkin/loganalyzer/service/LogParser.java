package com.maxlapushkin.loganalyzer.service;
import com.maxlapushkin.loganalyzer.model.LogEntry;
import com.maxlapushkin.loganalyzer.model.LogLevel;

import java.util.Optional;

public class LogParser {
    public Optional<LogEntry> parse(String line) {

        if (line == null) {
            return Optional.empty();
        }

        if (line.isBlank()){
            return Optional.empty();
        }

        LogLevel level;

        if (line.startsWith("INFO:")) {
            level = LogLevel.INFO;
        } else if (line.startsWith("WARN:")) {
            level = LogLevel.WARN;
        } else if (line.startsWith("ERROR:")) {
            level = LogLevel.ERROR;
        } else {
            return Optional.empty();
        }

        int index = line.indexOf(':');
        String message = line.substring(index+1);
        message = message.trim();
        if (message.isBlank()){
            return Optional.empty();
        }

        return Optional.of(new LogEntry(level,message));
    }

}
