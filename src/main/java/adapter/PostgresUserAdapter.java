package adapter;

import dao.PostgresUserDAO;
import entity.User;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PostgresUserAdapter implements IUserDataProvider {
    private final PostgresUserDAO dao;

    public PostgresUserAdapter(PostgresUserDAO dao) {
        this.dao = dao;
    }

    @Override
    public List<User> getUsers() {
        List<User> users = new ArrayList<>();
        try {
            ResultSet rs = dao.fetchUsers();
            while (rs.next()) {
                String name = rs.getString("name");
                int age = rs.getInt("age");
                users.add(new User(name, age));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return users;
    }

}
