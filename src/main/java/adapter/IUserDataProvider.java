package adapter;

import entity.User;

import java.util.List;


public interface IUserDataProvider {
    List<User> getUsers();
}
