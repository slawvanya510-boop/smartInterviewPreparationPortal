package com.smartinterview.ui;

import java.util.Scanner;

import com.smartinterview.service.QuizService;

public class StartQuizTest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println(" SMART INTERVIEW QUIZ PORTAL");
        System.out.println("=================================");

        System.out.println("Available Categories:");
        System.out.println("1. Java");
        System.out.println("2. SQL");
        System.out.println("3. Aptitude");

        System.out.print("\nEnter Category: ");
        String category = sc.nextLine();

        QuizService service = new QuizService();

        service.startQuiz(5, category);

        sc.close();
    }
}