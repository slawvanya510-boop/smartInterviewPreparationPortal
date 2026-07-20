package com.smartinterview.ui;

import java.util.Scanner;

import com.smartinterview.dao.UserDAO;
import com.smartinterview.model.User;

public class LoginTest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        UserDAO dao = new UserDAO();

        User user = dao.loginUser(email, password);

        if (user != null) {
            System.out.println("\nLogin Successful!");
            System.out.println("Welcome " + user.getFullName());
            System.out.println("Role: " + user.getRole());
        } else {
            System.out.println("\nLogin Failed!");
            System.out.println("Invalid Email or Password.");
        }

        sc.close();
    }
}