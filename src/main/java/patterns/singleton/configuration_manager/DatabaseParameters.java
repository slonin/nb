package patterns.singleton.configuration_manager;

public class DatabaseParameters {
    private String url;
    private String userName;
    private String password;

    public DatabaseParameters(String url, String userName, String password) {
        this.url = url;
        this.userName = userName;
        this.password = password;
    }

    public String getUrl() {
        return url;
    }

    public String getUserName() {
        return userName;
    }
}
