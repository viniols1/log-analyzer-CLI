package br.com.vinicius.loganalyzer.service;

import br.com.vinicius.loganalyzer.model.LogEntry;

public class LogParserService {

    public LogEntry parse(String line) {
        try {
            String[] parts = line.split(" ", 5);

            if (parts.length < 5) {
                return null;
            }

            return new LogEntry(
                    parts[0],
                    parts[1],
                    parts[2],
                    parts[3],
                    parts[4]
            );

        } catch (Exception e) {
            return null;
        }
    }
}
