package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import database.DBConnection;
import model.Feedback;

public class FeedbackDAO {

    // Submit Feedback
    public boolean submitFeedback(Feedback feedback) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "INSERT INTO feedback(user_id,category,rating,comments) VALUES(?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, feedback.getUserId());
            ps.setString(2, feedback.getCategory());
            ps.setInt(3, feedback.getRating());
            ps.setString(4, feedback.getComments());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // View All Feedback (Admin)
    public void viewAllFeedback() {

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                    "SELECT f.feedback_id,u.name,f.category,f.rating,f.comments "
                    + "FROM feedback f "
                    + "JOIN users u ON f.user_id=u.user_id";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n===== ALL FEEDBACK =====");

            while(rs.next()) {

                System.out.println(
                        rs.getInt("feedback_id")
                        + " | "
                        + rs.getString("name")
                        + " | "
                        + rs.getString("category")
                        + " | Rating: "
                        + rs.getInt("rating")
                        + " | "
                        + rs.getString("comments")
                );
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    // My Feedback (User)
    public void viewMyFeedback(int userId) {

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                    "SELECT feedback_id,category,rating,comments "
                    + "FROM feedback "
                    + "WHERE user_id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n===== MY FEEDBACK =====");

            boolean found = false;

            while(rs.next()) {

                found = true;

                System.out.println(
                        rs.getInt("feedback_id")
                        + " | "
                        + rs.getString("category")
                        + " | Rating: "
                        + rs.getInt("rating")
                        + " | "
                        + rs.getString("comments")
                );
            }

            if(!found) {
                System.out.println("No Feedback Submitted");
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    // Search Feedback by ID
    public void searchFeedback(int feedbackId) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "SELECT * FROM feedback WHERE feedback_id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, feedbackId);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                System.out.println("\n===== FEEDBACK DETAILS =====");

                System.out.println(
                        "Feedback ID : "
                        + rs.getInt("feedback_id"));

                System.out.println(
                        "User ID     : "
                        + rs.getInt("user_id"));

                System.out.println(
                        "Category    : "
                        + rs.getString("category"));

                System.out.println(
                        "Rating      : "
                        + rs.getInt("rating"));

                System.out.println(
                        "Comments    : "
                        + rs.getString("comments"));
            }
            else {

                System.out.println(
                        "Feedback Not Found");
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    // Delete Feedback
    public boolean deleteFeedback(int feedbackId) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "DELETE FROM feedback WHERE feedback_id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, feedbackId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Average Rating by Category
    public void averageRatingByCategory(String category) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "SELECT AVG(rating) AS avg_rating FROM feedback WHERE category=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, category);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                System.out.println(
                        "Average Rating for "
                        + category
                        + " : "
                        + rs.getDouble("avg_rating"));
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}