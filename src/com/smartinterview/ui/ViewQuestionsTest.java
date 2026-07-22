package com.smartinterview.ui;

import com.smartinterview.dao.QuestionDAO;

public class ViewQuestionsTest {

    public static void main(String[] args) {

        QuestionDAO dao = new QuestionDAO();

        dao.viewQuestions();

    }
}