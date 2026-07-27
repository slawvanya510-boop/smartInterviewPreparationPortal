package com.smartinterview.service;

import java.util.List;
import java.util.Scanner;

import com.smartinterview.dao.QuestionDAO;
import com.smartinterview.model.Question;
import com.smartinterview.dao.QuizResultDAO;
import com.smartinterview.model.QuizResult;

import com.smartinterview.dao.BadgeDAO;

public class QuizService {

    private QuestionDAO dao = new QuestionDAO();

   public void startQuiz(int userId, String category) {

        List<Question> questions = dao.getQuestionsByCategory(category);

        if (questions.isEmpty()) {
            System.out.println("No Questions Available!");
            return;
        }
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);

        int score = 0;

        for (Question q : questions) {

            System.out.println("\n--------------------------------");
            System.out.println(q.getQuestion());

            System.out.println("1. " + q.getOption1());
            System.out.println("2. " + q.getOption2());
            System.out.println("3. " + q.getOption3());
            System.out.println("4. " + q.getOption4());

            System.out.print("Enter Your Choice (1-4): ");
            int choice = sc.nextInt();

            String selectedAnswer = "";

            switch (choice) {

                case 1:
                    selectedAnswer = q.getOption1();
                    break;

                case 2:
                    selectedAnswer = q.getOption2();
                    break;

                case 3:
                    selectedAnswer = q.getOption3();
                    break;

                case 4:
                    selectedAnswer = q.getOption4();
                    break;

                default:
                    System.out.println("Invalid Choice!");
                    continue;
            }

            if (selectedAnswer.equalsIgnoreCase(q.getCorrectAnswer())) {
                score++;
            }
        }

        System.out.println("\n========================");
        System.out.println("Quiz Completed!");
        System.out.println("Your Score : " + score + " / " + questions.size());
        double percentage = ((double) score / questions.size()) * 100;

        BadgeDAO badgeDAO = new BadgeDAO();
        String badge = badgeDAO.getBadge(category, percentage);
        System.out.println("Percentage : " + percentage + "%");
        System.out.println("Badge Earned : " + badge);


QuizResult result = new QuizResult();

result.setUserId(userId);
result.setCategory(category);
result.setScore(score);
result.setTotalQuestions(questions.size());
result.setPercentage(percentage);
result.setBadge(badge);

QuizResultDAO resultDAO = new QuizResultDAO();

if (resultDAO.saveQuizResult(result)) {
    System.out.println("Quiz Result Saved Successfully!");
} else {
    System.out.println("Failed to Save Quiz Result!");
}
        //sc.close();
    }
}