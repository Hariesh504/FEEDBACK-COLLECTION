package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import database.DBConnection;
import model.User;

public class UserDAO {

    // Register User
    public boolean registerUser(User user) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "INSERT INTO users(name,email,password) VALUES(?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // User Login
    public boolean loginUser(String email,
                             String password) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "SELECT * FROM users WHERE email=? AND password=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // View All Users
    public void viewUsers() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM users";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n===== USER LIST =====");

            while(rs.next()) {

                System.out.println(
                        rs.getInt("user_id")
                        + " | "
                        + rs.getString("name")
                        + " | "
                        + rs.getString("email")
                );
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    // Delete User
    public boolean deleteUser(int userId) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "DELETE FROM users WHERE user_id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, userId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // View Profile
    public void viewProfile(String email) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "SELECT * FROM users WHERE email=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                System.out.println("\n===== PROFILE =====");

                System.out.println(
                        "User ID : "
                        + rs.getInt("user_id"));

                System.out.println(
                        "Name    : "
                        + rs.getString("name"));

                System.out.println(
                        "Email   : "
                        + rs.getString("email"));
            }
            else {

                System.out.println(
                        "Profile Not Found");
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    // Get User ID by Email
    public int getUserId(String email) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "SELECT user_id FROM users WHERE email=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                return rs.getInt("user_id");
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return -1;
    }
}