package database;

public class PostgresDB {
    private final static String URL = "jdbc:postgresql://localhost:5432/users";
    private final static String USER = "username-to-change";
    private final static String PASSWORD = "password-to-change";

    public static String getUrl() {
        return URL;
    }

    public static String getUser() {
        return USER;
    }

    public static String getPassword() {
        return PASSWORD;
    }

}

