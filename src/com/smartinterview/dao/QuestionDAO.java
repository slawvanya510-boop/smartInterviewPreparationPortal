package com.smartinterview.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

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
public boolean updateQuestion(Question question) {

    String sql = "UPDATE questions SET category=?, topic=?, question=?, option1=?, option2=?, option3=?, option4=?, correct_answer=? WHERE question_id=?";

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
        ps.setInt(9, question.getQuestionId());

        int rows = ps.executeUpdate();

        return rows > 0;

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}
public java.util.List<Question> getQuestionsByCategory(String category) {

    java.util.List<Question> questions = new java.util.ArrayList<>();

    String sql = "SELECT * FROM questions WHERE category = ?";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, category);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Question question = new Question();

            question.setQuestionId(rs.getInt("question_id"));
            question.setCategory(rs.getString("category"));
            question.setTopic(rs.getString("topic"));
            question.setQuestion(rs.getString("question"));
            question.setOption1(rs.getString("option1"));
            question.setOption2(rs.getString("option2"));
            question.setOption3(rs.getString("option3"));
            question.setOption4(rs.getString("option4"));
            question.setCorrectAnswer(rs.getString("correct_answer"));

            questions.add(question);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return questions;
}
}