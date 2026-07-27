package com.smartinterview.ui;

import java.util.Scanner;
import com.smartinterview.dao.UserDAO;
import com.smartinterview.dao.QuestionDAO;
import com.smartinterview.model.User;   
import com.smartinterview.model.Question;
import com.smartinterview.dao.QuizResultDAO;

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

    if (loggedInUser.getRole().equalsIgnoreCase("admin")) {

        System.out.println("\n========== ADMIN DASHBOARD =========");
        System.out.println("1. Add Question");
        System.out.println("2. View Questions");
        System.out.println("3. Update Question");
        System.out.println("4. Delete Question");
        System.out.println("5. Logout");
        System.out.print("\nEnter Choice: ");
        int adminChoice = sc.nextInt();
        sc.nextLine();
        switch (adminChoice) {

    case 1:

    Question question = new Question();

    System.out.print("Enter Category: ");
    question.setCategory(sc.nextLine());

    System.out.print("Enter Topic: ");
    question.setTopic(sc.nextLine());

    System.out.print("Enter Question: ");
    question.setQuestion(sc.nextLine());

    System.out.print("Enter Option 1: ");
    question.setOption1(sc.nextLine());

    System.out.print("Enter Option 2: ");
    question.setOption2(sc.nextLine());

    System.out.print("Enter Option 3: ");
    question.setOption3(sc.nextLine());

    System.out.print("Enter Option 4: ");
    question.setOption4(sc.nextLine());

    System.out.print("Enter Correct Answer: ");
    question.setCorrectAnswer(sc.nextLine());

    QuestionDAO questionDAO = new QuestionDAO();

    if (questionDAO.addQuestion(question)) {
        System.out.println("\nQuestion Added Successfully!");
    } else {
        System.out.println("\nFailed to Add Question!");
    }

    break;

    case 2:

    QuestionDAO questionDAO2 = new QuestionDAO();
    questionDAO2.viewQuestions();

    break;

    case 3:

    Question questionToUpdate = new Question();

    System.out.print("Enter Question ID: ");
    questionToUpdate.setQuestionId(sc.nextInt());
    sc.nextLine();

    System.out.print("Enter New Category: ");
    questionToUpdate.setCategory(sc.nextLine());

    System.out.print("Enter New Topic: ");
    questionToUpdate.setTopic(sc.nextLine());

    System.out.print("Enter New Question: ");
    questionToUpdate.setQuestion(sc.nextLine());

    System.out.print("Enter Option 1: ");
    questionToUpdate.setOption1(sc.nextLine());

    System.out.print("Enter Option 2: ");
    questionToUpdate.setOption2(sc.nextLine());

    System.out.print("Enter Option 3: ");
    questionToUpdate.setOption3(sc.nextLine());

    System.out.print("Enter Option 4: ");
    questionToUpdate.setOption4(sc.nextLine());

    System.out.print("Enter Correct Answer: ");
    questionToUpdate.setCorrectAnswer(sc.nextLine());

    QuestionDAO updateDAO = new QuestionDAO();

    if (updateDAO.updateQuestion(questionToUpdate)) {
        System.out.println("\nQuestion Updated Successfully!");
    } else {
        System.out.println("\nFailed to Update Question!");
    }

    break;

    case 4:

    System.out.print("Enter Question ID to Delete: ");
    int deleteId = sc.nextInt();
    sc.nextLine();

    QuestionDAO deleteDAO = new QuestionDAO();

    if (deleteDAO.deleteQuestion(deleteId)) {
        System.out.println("\nQuestion Deleted Successfully!");
    } else {
        System.out.println("\nQuestion Not Found!");
    }

    break;

    case 5:
        System.out.println("Logout Successful");
        break;

    default:
        System.out.println("Invalid Choice");
}

    } else {

        System.out.println("\n========== STUDENT DASHBOARD =========");
        System.out.println("1. Start Quiz");
        System.out.println("2. View Previous Results");
        System.out.println("3. Logout");
        System.out.print("\nEnter Choice: ");
        int studentChoice = sc.nextInt();
        sc.nextLine();
        switch (studentChoice) {

    case 1:

        System.out.print("Enter Quiz Category (Java/SQL/Aptitude): ");
        String category = sc.nextLine();

        com.smartinterview.service.QuizService quizService = new com.smartinterview.service.QuizService();

        quizService.startQuiz(loggedInUser.getUserId(), category);

        break;

    case 2:

    QuizResultDAO resultDAO = new QuizResultDAO();

    resultDAO.viewResults(loggedInUser.getUserId());

    break;

    case 3:

        System.out.println("Logout Successful");
        break;

    default:

        System.out.println("Invalid Choice");
}
    }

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