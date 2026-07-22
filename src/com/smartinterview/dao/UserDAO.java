package com.smartinterview.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.smartinterview.config.DBConnection;
import com.smartinterview.model.Question;

public class QuestionDAO {

    public boolean addQuestion(Question question) {

        String sql = "INSERT INTO questions(category, topic, question, option1, option2, option3, option4, correct_answer) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, question.getCategory());
            ps.setString(2, question.getTopic());
            ps.setString(3, question.getQuestion());
            ps.setString(4, question.getOption1());
            ps.setString(5, question.getOption2());
            ps.setString(6, question.getOption3());
            ps.setString(7, question.getOption4());
            ps.setString(8, question.getCorrectAnswer());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}