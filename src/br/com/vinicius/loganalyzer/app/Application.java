package br.com.vinicius.loganalyzer.app;

import br.com.vinicius.loganalyzer.model.LogEntry;
import br.com.vinicius.loganalyzer.report.ConsoleReportGenerator;
import br.com.vinicius.loganalyzer.service.LogAnalysisService;
import br.com.vinicius.loganalyzer.service.LogParserService;
import br.com.vinicius.loganalyzer.service.LogReaderService;
import br.com.vinicius.loganalyzer.util.Constants;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Application {

    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Informe o caminho do arquivo de log como argumento.");
            return;
        }

        String filePath = args[0];

        LogReaderService readerService = new LogReaderService();
        LogParserService parserService = new LogParserService();
        LogAnalysisService analysisService = new LogAnalysisService();
        ConsoleReportGenerator reportGenerator = new ConsoleReportGenerator();

        try {
            List<String> lines = readerService.readLogFile(filePath);
            List<LogEntry> entries = new ArrayList<>();

            for (String line : lines) {
                LogEntry entry = parserService.parse(line);
                if (entry != null) {
                    entries.add(entry);
                }
            }

            int total = entries.size();
            int info = analysisService.countByLevel(entries, Constants.LEVEL_INFO);
            int warning = analysisService.countByLevel(entries, Constants.LEVEL_WARNING);
            int error = analysisService.countByLevel(entries, Constants.LEVEL_ERROR);

            Map<String, Integer> errorsByIp = analysisService.countErrorsByIp(entries);

            reportGenerator.printReport(
                    total,
                    info,
                    warning,
                    error,
                    analysisService.topIpsWithErrors(errorsByIp, 3)
            );

        } catch (Exception e) {
            System.out.println("Erro ao processar o arquivo: " + e.getMessage());
        }
    }
}
