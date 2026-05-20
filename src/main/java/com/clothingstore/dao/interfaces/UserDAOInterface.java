package com.clothingstore.dao.interfaces;

import com.clothingstore.model.User;

public interface UserDAOInterface {
    int insertUser(String name, String password, String email);
    User getUser(String name);
    User getUserById(int userId);
    boolean updatePassword(int userId, String hashedPassword);
}
