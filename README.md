# Log Analyzer (Java)

A simple backend-style log processing application written in Java.

The application reads a log file, parses log entries, calculates statistics by log level, and writes a summary report.

## Features

- Reads input file from `resources`
- Parses log lines into structured `LogEntry` objects
- Aggregates statistics by `LogLevel`
- Writes formatted report to output
- Layered package structure (app / io / model / service)

## Project Structure

com.maxlapushkin.loganalyzer  
- `app` – application entry point  
- `io` – file loading and report writing  
- `model` – domain objects (`LogEntry`, `LogLevel`)  
- `service` – parsing and statistics logic  

## How It Works

1. `InputLoader` reads lines from the log file.
2. `LogParser` converts raw text into `LogEntry`.
3. `LogStatsService` aggregates statistics.
4. `ReportWriter` outputs the results.

## Example Input
INFO: app started
WARN: low disk
ERROR: failed to connect
hello just text
INFO: user logged in

## Current Version

- Single-threaded processing
- No unit tests yet
- Designed for clarity and separation of concerns

Multithreading and automated tests will be added in future updates.
