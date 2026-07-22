package com.smartinterview.ui;

import java.util.Scanner;

import com.smartinterview.dao.QuestionDAO;

public class DeleteQuestionTest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Question ID to Delete: ");
        int id = sc.nextInt();

        QuestionDAO dao = new QuestionDAO();

        if (dao.deleteQuestion(id)) {
            System.out.println("Question Deleted Successfully!");
        } else {
            System.out.println("Question Not Found!");
        }

        sc.close();
    }
}