package dao;

import database.DBConnection;
import model.Feedback;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class FeedbackDAO {

    public boolean submitFeedback(Feedback feedback) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO feedback(user_id,category,rating,comments) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, feedback.getUserId());
            ps.setString(2, feedback.getCategory());
            ps.setInt(3, feedback.getRating());
            ps.setString(4, feedback.getComments());
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Feedback> getAllFeedback() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT f.feedback_id,f.user_id,u.name,f.category,f.rating,f.comments "
                    + "FROM feedback f "
                    + "JOIN users u ON f.user_id=u.user_id";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            List<Feedback> list = new ArrayList<>();
            while (rs.next()) {
                list.add(new Feedback(
                        rs.getInt("feedback_id"),
                        rs.getInt("user_id"),
                        rs.getString("category"),
                        rs.getInt("rating"),
                        rs.getString("comments"),
                        rs.getString("name")
                ));
            }
            return list;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }

    public List<Feedback> getFeedbackByUserId(int userId) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT feedback_id,user_id,category,rating,comments FROM feedback WHERE user_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            List<Feedback> list = new ArrayList<>();
            while (rs.next()) {
                list.add(new Feedback(
                        rs.getInt("feedback_id"),
                        rs.getInt("user_id"),
                        rs.getString("category"),
                        rs.getInt("rating"),
                        rs.getString("comments"),
                        null
                ));
            }
            return list;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }

    public boolean deleteFeedback(int feedbackId) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "DELETE FROM feedback WHERE feedback_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, feedbackId);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public double averageRatingByCategory(String category) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT AVG(rating) AS avg_rating FROM feedback WHERE category=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, category);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble("avg_rating");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
}
