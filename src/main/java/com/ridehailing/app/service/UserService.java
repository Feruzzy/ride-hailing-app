package com.ridehailing.app.service;

import com.ridehailing.app.model.User;

public interface UserService {
    User createUser(User user);
    User getUserById(String id);
    User getUserByEmail(String email);
    User updateUser(String id, User user);
    void deleteUser(String id);

}
