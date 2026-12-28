package main;

import java.util.Scanner;

import dao.AdminDAO;
import dao.FeedbackDAO;
import dao.UserDAO;
import model.Admin;
import model.Feedback;
import model.User;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserDAO userDAO = new UserDAO();
        FeedbackDAO feedbackDAO = new FeedbackDAO();
        AdminDAO adminDAO = new AdminDAO();

        while (true) {

            System.out.println("\n=================================");
            System.out.println(" FEEDBACK COLLECTION SYSTEM ");
            System.out.println("=================================");
            System.out.println("1. Admin");
            System.out.println("2. User");
            System.out.println("3. Exit");
            System.out.print("Enter Choice: ");

            int roleChoice = sc.nextInt();
            sc.nextLine();

            switch (roleChoice) {

            // ADMIN
            case 1:

                System.out.print("Enter Admin Username: ");
                String adminUsername = sc.nextLine();

                System.out.print("Enter Admin Password: ");
                String adminPass = sc.nextLine();

                if (!adminDAO.loginAdmin(adminUsername, adminPass)) {
                    System.out.println("Invalid Username or Password!");
                    break;
                }

                while (true) {

                    System.out.println("\n===== ADMIN MENU =====");
                    System.out.println("1. View All Feedback");
                    System.out.println("2. Search Feedback by ID");
                    System.out.println("3. Delete Feedback");
                    System.out.println("4. View Users");
                    System.out.println("5. Delete User");
                    System.out.println("6. Average Rating by Category");
                    System.out.println("7. Add New Admin");
                    System.out.println("8. View All Admins");
                    System.out.println("9. Delete Admin");
                    System.out.println("10. Change Admin Password");
                    System.out.println("11. Logout");

                    System.out.print("Enter Choice: ");

                    int adminChoice = sc.nextInt();
                    sc.nextLine();

                    switch (adminChoice) {

                    case 1:

                        feedbackDAO.viewAllFeedback();
                        break;

                    case 2:

                        System.out.print("Enter Feedback ID: ");
                        int searchId = sc.nextInt();

                        feedbackDAO.searchFeedback(searchId);
                        break;

                    case 3:

                        System.out.print("Enter Feedback ID: ");
                        int feedbackId = sc.nextInt();

                        if (feedbackDAO.deleteFeedback(feedbackId))
                            System.out.println("Feedback Deleted");
                        else
                            System.out.println("Feedback Not Found");

                        break;

                    case 4:

                        userDAO.viewUsers();
                        break;

                    case 5:

                        System.out.print("Enter User ID: ");
                        int userId = sc.nextInt();

                        if (userDAO.deleteUser(userId))
                            System.out.println("User Deleted");
                        else
                            System.out.println("User Not Found");

                        break;

                    case 6:

                        System.out.print("Enter Category: ");
                        String avgCategory = sc.nextLine();

                        feedbackDAO.averageRatingByCategory(avgCategory);
                        break;

                    case 7:

                        System.out.print("New Admin Username: ");
                        String newAdminUsername = sc.nextLine();

                        System.out.print("New Admin Password: ");
                        String newAdminPassword = sc.nextLine();

                        Admin newAdmin = new Admin(newAdminUsername, newAdminPassword);

                        if (adminDAO.addAdmin(newAdmin))
                            System.out.println("Admin Added Successfully");
                        else
                            System.out.println("Failed to Add Admin");

                        break;

                    case 8:

                        adminDAO.viewAllAdmins();
                        break;

                    case 9:

                        System.out.print("Enter Admin ID to Delete: ");
                        int delAdminId = sc.nextInt();
                        sc.nextLine();

                        if (adminDAO.deleteAdmin(delAdminId))
                            System.out.println("Admin Deleted");
                        else
                            System.out.println("Admin Not Found");

                        break;

                    case 10:

                        System.out.print("Enter Admin Username: ");
                        String changeUsername = sc.nextLine();

                        System.out.print("Enter New Password: ");
                        String changedPassword = sc.nextLine();

                        if (adminDAO.updatePassword(changeUsername, changedPassword))
                            System.out.println("Password Updated Successfully");
                        else
                            System.out.println("Admin Not Found");

                        break;

                    case 11:

                        System.out.println("Admin Logged Out");
                        break;

                    default:

                        System.out.println("Invalid Choice");
                    }

                    if (adminChoice == 11)
                        break;
                }

                break;

            // USER
            case 2:

                while (true) {

                    System.out.println("\n===== USER MENU =====");
                    System.out.println("1. Register");
                    System.out.println("2. Login");
                    System.out.println("3. Back");

                    System.out.print("Enter Choice: ");

                    int userChoice = sc.nextInt();
                    sc.nextLine();

                    switch (userChoice) {

                    case 1:

                        System.out.print("Name: ");
                        String name = sc.nextLine();

                        System.out.print("Email: ");
                        String email = sc.nextLine();

                        System.out.print("Password: ");
                        String password = sc.nextLine();

                        User user =
                                new User(
                                        name,
                                        email,
                                        password
                                );

                        if (userDAO.registerUser(user))
                            System.out.println("Registration Successful");
                        else
                            System.out.println("Failed");

                        break;

                    case 2:

                        System.out.print("Email: ");
                        String loginEmail = sc.nextLine();

                        System.out.print("Password: ");
                        String loginPassword = sc.nextLine();

                        if (userDAO.loginUser(
                                loginEmail,
                                loginPassword)) {

                            int userId =
                                    userDAO.getUserId(
                                            loginEmail);

                            while (true) {

                                System.out.println(
                                        "\n===== USER DASHBOARD =====");

                                System.out.println(
                                        "1. View Profile");

                                System.out.println(
                                        "2. Submit Feedback");

                                System.out.println(
                                        "3. My Feedback");

                                System.out.println(
                                        "4. Logout");

                                System.out.print(
                                        "Enter Choice: ");

                                int dashboardChoice =
                                        sc.nextInt();

                                sc.nextLine();

                                switch (dashboardChoice) {

                                case 1:

                                    userDAO.viewProfile(
                                            loginEmail);

                                    break;

                                case 2:

                                    System.out.print(
                                            "Category (e.g. Service, Product, Support): ");

                                    String category =
                                            sc.nextLine();

                                    System.out.print(
                                            "Rating (1-5): ");

                                    int rating =
                                            sc.nextInt();

                                    sc.nextLine();

                                    System.out.print(
                                            "Comments: ");

                                    String comments =
                                            sc.nextLine();

                                    Feedback feedback =
                                            new Feedback(
                                                    userId,
                                                    category,
                                                    rating,
                                                    comments);
                            if (feedbackDAO
                                            .submitFeedback(
                                                    feedback))
                                        System.out.println(
                                                "Feedback Submitted");
                                    else
                                        System.out.println(
                                                "Failed");

                                    break;

                                case 3:

                                    feedbackDAO
                                            .viewMyFeedback(
                                                    userId);

                                    break;

                                case 4:

                                    System.out.println(
                                            "Logged Out");
                                    break;

                                default:

                                    System.out.println(
                                            "Invalid Choice");
                                }

                                if (dashboardChoice == 4)
                                    break;
                            }

                        } else {

                            System.out.println(
                                    "Invalid Email or Password");
                        }

                        break;

                    case 3:

                        break;

                    default:

                        System.out.println("Invalid Choice");
                    }

                    if (userChoice == 3)
                        break;
                }

                break;

            case 3:

                System.out.println("Thank You!");
                sc.close();
                System.exit(0);

            default:

                System.out.println("Invalid Choice");
            }
        }
    }
}