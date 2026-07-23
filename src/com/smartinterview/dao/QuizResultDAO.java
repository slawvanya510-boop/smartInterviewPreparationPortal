package com.smartinterview.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.smartinterview.config.DBConnection;
import com.smartinterview.model.QuizResult;

public class QuizResultDAO {

    public boolean saveQuizResult(QuizResult result) {

        String sql = "INSERT INTO quiz_results(user_id, category, score, total_questions, percentage, badge) VALUES (?, ?, ?, ?, ?, ?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, result.getUserId());
            ps.setString(2, result.getCategory());
            ps.setInt(3, result.getScore());
            ps.setInt(4, result.getTotalQuestions());
            ps.setDouble(5, result.getPercentage());
            ps.setString(6, result.getBadge());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}