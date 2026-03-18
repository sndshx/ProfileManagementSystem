package com.profilemanagement.controller;

import com.profilemanagement.dao.UserDAO;
import com.profilemanagement.model.User;

import java.util.List;

public class UserController {

    private final UserDAO userDAO;

    public UserController() {
        userDAO = new UserDAO();
    }

    public boolean addUser(String name, String email, String password) {
        User user = new User(name, email, password);
        return userDAO.insertUser(user);
    }

    public List<User> getAllUsers() {
        return userDAO.getAllUsers();
    }

    public User getUserById(int id) {
        return userDAO.getUserById(id);
    }
}