package patterns.singleton.logger;

import java.util.ArrayList;

public class Logger {
    private static Logger instance;
    private ArrayList<String> events = new ArrayList<>();
    private ArrayList<String> errors = new ArrayList<>();
    private ArrayList<String> warnings = new ArrayList<>();

    private Logger() {
    }

    public static Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }

        return instance;
    }

    public ArrayList<String> getEvents() {
        return events;
    }

    public ArrayList<String> getErrors() {
        return errors;
    }

    public ArrayList<String> getWarnings() {
        return warnings;
    }

    public void logEvent(String event) {
        events.add(event);
        System.out.println("Event: " + event);
    }

    public void logError(String error) {
        errors.add(error);
        System.out.println("Error: " + error);
    }

    public void logWarning(String warning) {
        warnings.add(warning);
        System.out.println("Warning: " + warning);
    }


}
