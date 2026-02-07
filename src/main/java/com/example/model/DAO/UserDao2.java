package com.example.model.DAO;

import java.util.List;

import com.example.model.User;

public interface UserDao2 {
    void insert(User user);
    User findById(String id);
    User findByEmail(String email);
    List<User> findAll();
    void update(User user);
    void delete(String id);
}