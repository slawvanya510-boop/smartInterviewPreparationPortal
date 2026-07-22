package com.smartinterview.ui;

import com.smartinterview.dao.QuestionDAO;
import com.smartinterview.model.Question;

public class AddQuestionTest {

    public static void main(String[] args) {

        Question question = new Question();

        question.setCategory("Java");
        question.setTopic("OOP");

        question.setQuestion("Which keyword is used for inheritance?");

        question.setOption1("this");
        question.setOption2("super");
        question.setOption3("extends");
        question.setOption4("implements");

        question.setCorrectAnswer("extends");

        QuestionDAO dao = new QuestionDAO();

        if (dao.addQuestion(question)) {
            System.out.println("Question Added Successfully!");
        } else {
            System.out.println("Failed to Add Question!");
        }
    }
}