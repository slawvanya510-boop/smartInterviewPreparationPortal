package com.smartinterview.ui;

import com.smartinterview.dao.UserDAO;
import com.smartinterview.model.User;

public class AddUserTest {

    public static void main(String[] args) {

        User user = new User();

        user.setFullName("Lawvanya");
        user.setEmail("lawvanya@gmail.com");
        user.setPassword("12345");
        user.setRole("Student");

        UserDAO dao = new UserDAO();

        if (dao.addUser(user)) {
            System.out.println("User Added Successfully!");
        } else {
            System.out.println("Failed to Add User!");
        }
        dao.viewUsers();
    }
}