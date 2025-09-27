import adapter.IUserDataProvider;
import adapter.PostgresUserAdapter;
import dao.PostgresUserDAO;
import entity.User;
import database.PostgresDB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;


public class Main {
    public static void main(String[] args) throws SQLException {

        Connection connection = DriverManager.getConnection(
                PostgresDB.getUrl(),
                PostgresDB.getUser(),
                PostgresDB.getPassword()
        );

        PostgresUserDAO dao = new PostgresUserDAO(connection);
        IUserDataProvider adapter = new PostgresUserAdapter(dao);

        List<User> users = adapter.getUsers();

        System.out.println("Users: " + users);

        connection.close();

    }
}
