package com.smartinterview.ui;

import com.smartinterview.dao.QuestionDAO;
import com.smartinterview.model.Question;

public class UpdateQuestionTest {

    public static void main(String[] args) {

        Question question = new Question();

        // Existing Question ID
        question.setQuestionId(1);

        question.setCategory("Java");
        question.setTopic("OOP");

        question.setQuestion("What is OOP?");

        question.setOption1("Object Oriented Programming");
        question.setOption2("Only One Program");
        question.setOption3("Open Office Program");
        question.setOption4("Object Open Programming");

        question.setCorrectAnswer("Object Oriented Programming");

        QuestionDAO dao = new QuestionDAO();

        if (dao.updateQuestion(question)) {
            System.out.println("Question Updated Successfully!");
        } else {
            System.out.println("Question Update Failed!");
        }
    }
}