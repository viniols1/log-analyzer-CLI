package br.com.vinicius.loganalyzer.service;

import br.com.vinicius.loganalyzer.model.LogEntry;
import br.com.vinicius.loganalyzer.util.Constants;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LogAnalysisService {

    public int countByLevel(List<LogEntry> entries, String level) {
        return (int) entries.stream()
                .filter(e -> e.getLevel().equalsIgnoreCase(level))
                .count();
    }

    public Map<String, Integer> countErrorsByIp(List<LogEntry> entries) {
        Map<String, Integer> errorCount = new HashMap<>();

        for (LogEntry entry : entries) {
            if (Constants.LEVEL_ERROR.equalsIgnoreCase(entry.getLevel())) {
                errorCount.put(
                        entry.getIp(),
                        errorCount.getOrDefault(entry.getIp(), 0) + 1
                );
            }
        }

        return errorCount;
    }

    public List<Map.Entry<String, Integer>> topIpsWithErrors(Map<String, Integer> map, int limit) {
        return map.entrySet()
                .stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(limit)
                .collect(Collectors.toList());
    }
}
