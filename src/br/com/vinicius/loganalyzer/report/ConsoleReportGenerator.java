package br.com.vinicius.loganalyzer.report;

import java.util.List;
import java.util.Map;

public class ConsoleReportGenerator {

    public void printReport(
            int total,
            int info,
            int warning,
            int error,
            List<Map.Entry<String, Integer>> topIps) {

        System.out.println("===== RELATÓRIO DE LOG =====");
        System.out.println("Total de eventos: " + total);
        System.out.println("INFO: " + info);
        System.out.println("WARNING: " + warning);
        System.out.println("ERROR: " + error);
        System.out.println();
        System.out.println("Top IPs com ERROR:");

        int position = 1;
        for (Map.Entry<String, Integer> entry : topIps) {
            System.out.println(position + ". " + entry.getKey() + " - " + entry.getValue() + " erros");
            position++;
        }
    }
}
