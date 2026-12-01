package patterns.singleton.configuration_manager;

public class ConfigurationManager {
    private static ConfigurationManager instance;
    private DatabaseParameters databaseParameters =
            new DatabaseParameters("/db.json", "Alex", "*****");
    private String filesPath = "/files";
    private LogSettings logSettings = new LogSettings("level", "/logs");

    private ConfigurationManager() {
    }

    public static ConfigurationManager getInstance() {
        if (instance == null) {
            instance = new ConfigurationManager();
        }

        return instance;
    }

    public DatabaseParameters getDatabaseParameters() {
        return databaseParameters;
    }

    public String getFilesPath() {
        return filesPath;
    }

    public LogSettings getLogSettings() {
        return logSettings;
    }
}
