package com.smartinterview.ui;

import java.util.Scanner;
import com.smartinterview.dao.UserDAO;
import com.smartinterview.model.User;   

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {

            System.out.println("\n========================================");
            System.out.println(" SMART INTERVIEW PREPARATION PORTAL");
            System.out.println("========================================");
            System.out.println("1. Add User");
            System.out.println("2. View Users");
            System.out.println("3. Login");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

    sc.nextLine(); // clear buffer

    User user = new User();

    System.out.print("Enter Full Name: ");
    user.setFullName(sc.nextLine());

    System.out.print("Enter Email: ");
    user.setEmail(sc.nextLine());

    System.out.print("Enter Password: ");
    user.setPassword(sc.nextLine());

    System.out.print("Enter Role: ");
    user.setRole(sc.nextLine());

    UserDAO dao = new UserDAO();

    if (dao.addUser(user)) {
        System.out.println("User Added Successfully!");
    } else {
        System.out.println("Failed to Add User!");
    }

    break;

                case 2:

    UserDAO dao2 = new UserDAO();
    dao2.viewUsers();

    break;

                case 3:

    sc.nextLine(); // Clear buffer

    System.out.print("Enter Email: ");
    String email = sc.nextLine();

    System.out.print("Enter Password: ");
    String password = sc.nextLine();

    UserDAO dao3 = new UserDAO();

    User loggedInUser = dao3.loginUser(email, password);

    if (loggedInUser != null) {
        System.out.println("\nLogin Successful!");
        System.out.println("Welcome " + loggedInUser.getFullName());
        System.out.println("Role: " + loggedInUser.getRole());
    } else {
        System.out.println("\nInvalid Email or Password!");
    }

    break;

                case 4:
                    System.out.println("Thank you for using Smart Interview Preparation Portal!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}