package com.smartinterview.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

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
    public void viewResults(int userId) {

    String sql = "SELECT * FROM quiz_results WHERE user_id = ?";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, userId);

        ResultSet rs = ps.executeQuery();

        System.out.println("\n========== PREVIOUS RESULTS ==========");

        while (rs.next()) {

            System.out.println("----------------------------------");
            System.out.println("Category : " + rs.getString("category"));
            System.out.println("Score : " + rs.getInt("score") + "/" + rs.getInt("total_questions"));
            System.out.println("Percentage : " + rs.getDouble("percentage") + "%");
            System.out.println("Badge : " + rs.getString("badge"));
            System.out.println("Attempt Date : " + rs.getTimestamp("attempt_date"));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}
}