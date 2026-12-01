package patterns.singleton.configuration_manager;

public class LogSettings {
    private String logLevel;
    private String logFilePath;

    public LogSettings(String logLevel, String logFilePath) {
        this.logLevel = logLevel;
        this.logFilePath = logFilePath;
    }

    public String getLogLevel() {
        return logLevel;
    }

    public String getLogFilePath() {
        return logFilePath;
    }
}
