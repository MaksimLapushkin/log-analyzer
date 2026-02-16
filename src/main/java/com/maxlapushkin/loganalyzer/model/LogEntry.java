package com.maxlapushkin.loganalyzer.model;

public class LogEntry {
    private final LogLevel level;
    private final String message;

    public LogEntry (LogLevel level, String message){
        this.level=level;
        this.message=message;
    }

    public LogLevel getLevel() {
        return this.level;
    }

    public String getMessage() {
        return this.message;
    }


    @Override
    public String toString(){
        return "LogEntry{level=" + level + ", message='" + message + "'}";
    }
}
