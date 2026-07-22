package com.smartinterview.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.smartinterview.config.DBConnection;
import com.smartinterview.model.Question;

public class QuestionDAO {

    public boolean addQuestion(Question question) {

        String sql = "INSERT INTO questions(question_text, category, difficulty, answer) VALUES (?, ?, ?, ?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, question.getQuestionText());
            ps.setString(2, question.getCategory());
            ps.setString(3, question.getDifficulty());
            ps.setString(4, question.getAnswer());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    public void viewQuestions() {

    String sql = "SELECT * FROM questions";

    try {

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        System.out.println("\n========== QUESTIONS ==========");

        while (rs.next()) {

            System.out.println("----------------------------------");
            System.out.println("ID : " + rs.getInt("question_id"));
            System.out.println("Category : " + rs.getString("category"));
            System.out.println("Topic : " + rs.getString("topic"));
            System.out.println("Question : " + rs.getString("question"));
            System.out.println("1. " + rs.getString("option1"));
            System.out.println("2. " + rs.getString("option2"));
            System.out.println("3. " + rs.getString("option3"));
            System.out.println("4. " + rs.getString("option4"));
            System.out.println("Answer : " + rs.getString("correct_answer"));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}
public boolean deleteQuestion(int questionId) {

    String sql = "DELETE FROM questions WHERE question_id = ?";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, questionId);

        int rows = ps.executeUpdate();

        return rows > 0;

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}
}