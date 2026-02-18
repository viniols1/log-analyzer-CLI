package br.com.vinicius.loganalyzer.model;

public class LogEntry {

    private String date;
    private String time;
    private String level;
    private String ip;
    private String message;

    public LogEntry(String date, String time, String level, String ip, String message) {
        this.date = date;
        this.time = time;
        this.level = level;
        this.ip = ip;
        this.message = message;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public String getLevel() {
        return level;
    }

    public String getIp() {
        return ip;
    }

    public String getMessage() {
        return message;
    }
}
