package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import database.DBConnection;
import model.Admin;

public class AdminDAO {

    // Admin Login
    public boolean loginAdmin(String username,
                              String password) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "SELECT * FROM admins WHERE username=? AND password=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Add New Admin
    public boolean addAdmin(Admin admin) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "INSERT INTO admins(username,password) VALUES(?,?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, admin.getUsername());
            ps.setString(2, admin.getPassword());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // View All Admins
    public void viewAllAdmins() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT admin_id,username FROM admins";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n===== ADMIN LIST =====");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println(
                        rs.getInt("admin_id")
                        + " | "
                        + rs.getString("username")
                );
            }

            if (!found) {
                System.out.println("No Admins Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete Admin by ID
    public boolean deleteAdmin(int adminId) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "DELETE FROM admins WHERE admin_id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, adminId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Update Admin Password
    public boolean updatePassword(String username,
                                  String newPassword) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "UPDATE admins SET password=? WHERE username=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, newPassword);
            ps.setString(2, username);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Get Admin by Username
    public Admin getAdminByUsername(String username) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "SELECT * FROM admins WHERE username=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new Admin(
                        rs.getInt("admin_id"),
                        rs.getString("username"),
                        rs.getString("password")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}
