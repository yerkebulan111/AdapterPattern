package dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class PostgresUserDAO {
    private final Connection connection;

    public PostgresUserDAO(Connection connection) {
        this.connection = connection;
    }


    public ResultSet fetchUsers() throws SQLException {
        Statement stmt = connection.createStatement();
        return stmt.executeQuery("SELECT name, age FROM users");
    }
}
