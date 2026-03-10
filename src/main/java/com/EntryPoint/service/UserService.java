package com.EntryPoint.service;

import com.EntryPoint.model.User;

import java.util.ArrayList;
import java.util.Map;

import org.springframework.stereotype.Service;
import java.util.*;

//in memory storage

@Service
public class UserService {
    private Map<String, User> users = new HashMap<>();

    public UserService() {
        // sample data
        users.put("1", new User("1", "John", "gog@gmail.com"));
        users.put("2", new User("2", "Sam", "gog2@gmail.com"));
    };

    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }

    public User getUserById(String id) {
        return users.get(id);
    }

    public User getUserByName(String name) {
        return users.get(name);
    }

    public User createUser(User user) {
        users.put(user.getId(), user);
        return user;
    }

    public User updateUser(String id, User user) {
        user.setId(id);
        users.put(id, user);
        return user;
    }

    public boolean deleteUser(String id) {
        return users.remove(id) != null;
    }

}
