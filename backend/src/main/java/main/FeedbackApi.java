package main;

import dao.AdminDAO;
import dao.FeedbackDAO;
import dao.UserDAO;
import io.javalin.Javalin;
import io.javalin.http.Context;
import model.Feedback;
import model.User;
import java.util.HashMap;
import java.util.Map;

public class FeedbackApi {

    private static final String API_PREFIX = "/api";

    public static void main(String[] args) {
        UserDAO userDAO = new UserDAO();
        FeedbackDAO feedbackDAO = new FeedbackDAO();
        AdminDAO adminDAO = new AdminDAO();

        Javalin app = Javalin.create(config -> {
            config.plugins.enableCors(cors -> cors.add(it -> it.anyHost()));
        }).start(7000);

        app.post(API_PREFIX + "/users/register", ctx -> registerUser(ctx, userDAO));
        app.post(API_PREFIX + "/users/login", ctx -> loginUser(ctx, userDAO));
        app.get(API_PREFIX + "/users", ctx -> ctx.json(userDAO.getAllUsers()));
        app.delete(API_PREFIX + "/users/{id}", ctx -> deleteUser(ctx, userDAO));

        app.post(API_PREFIX + "/feedback", ctx -> submitFeedback(ctx, feedbackDAO, userDAO));
        app.get(API_PREFIX + "/feedback", ctx -> ctx.json(feedbackDAO.getAllFeedback()));
        app.get(API_PREFIX + "/feedback/user/{userId}", ctx -> getFeedbackByUser(ctx, feedbackDAO));
        app.delete(API_PREFIX + "/feedback/{id}", ctx -> deleteFeedback(ctx, feedbackDAO));
        app.get(API_PREFIX + "/feedback/average", ctx -> getAverageRating(ctx, feedbackDAO));

        app.post(API_PREFIX + "/admin/login", ctx -> loginAdmin(ctx, adminDAO));

        app.options("/*", ctx -> {
            ctx.header("Access-Control-Allow-Origin", "*");
            ctx.header("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
            ctx.header("Access-Control-Allow-Headers", "Content-Type, Authorization");
            ctx.status(204);
        });

        app.exception(Exception.class, (e, ctx) -> {
            ctx.status(500).json(Map.of("error", e.getMessage()));
            e.printStackTrace();
        });
    }

    private static void registerUser(Context ctx, UserDAO userDAO) {
        User user = ctx.bodyAsClass(User.class);
        if (user.getName() == null || user.getEmail() == null || user.getPassword() == null) {
            ctx.status(400).json(Map.of("success", false, "message", "Missing required fields."));
            return;
        }
        if (userDAO.emailExists(user.getEmail())) {
            ctx.status(400).json(Map.of("success", false, "message", "Email already registered."));
            return;
        }
        if (userDAO.registerUser(user)) {
            User stored = userDAO.getUserByEmail(user.getEmail());
            ctx.json(Map.of("success", true, "user", stored));
        } else {
            ctx.status(500).json(Map.of("success", false, "message", "Failed to register user."));
        }
    }

    private static void loginUser(Context ctx, UserDAO userDAO) {
        Map<String, String> payload = ctx.bodyAsClass(Map.class);
        String email = payload.get("email");
        String password = payload.get("password");
        if (userDAO.loginUser(email, password)) {
            User user = userDAO.getUserByEmail(email);
            ctx.json(Map.of("success", true, "user", user));
        } else {
            ctx.status(401).json(Map.of("success", false, "message", "Invalid email or password."));
        }
    }

    private static void deleteUser(Context ctx, UserDAO userDAO) {
        int id = Integer.parseInt(ctx.pathParam("id"));
        if (userDAO.deleteUser(id)) {
            ctx.json(Map.of("success", true));
        } else {
            ctx.status(404).json(Map.of("success", false, "message", "User not found."));
        }
    }

    private static void submitFeedback(Context ctx, FeedbackDAO feedbackDAO, UserDAO userDAO) {
        Feedback feedback = ctx.bodyAsClass(Feedback.class);
        if (feedback.getUserId() <= 0 || feedback.getCategory() == null || feedback.getComments() == null) {
            ctx.status(400).json(Map.of("success", false, "message", "Missing required feedback fields."));
            return;
        }
        if (!userDAO.userExists(feedback.getUserId())) {
            ctx.status(404).json(Map.of("success", false, "message", "User not found."));
            return;
        }
        if (feedbackDAO.submitFeedback(feedback)) {
            ctx.json(Map.of("success", true));
        } else {
            ctx.status(500).json(Map.of("success", false, "message", "Failed to submit feedback."));
        }
    }

    private static void getFeedbackByUser(Context ctx, FeedbackDAO feedbackDAO) {
        int userId = Integer.parseInt(ctx.pathParam("userId"));
        ctx.json(feedbackDAO.getFeedbackByUserId(userId));
    }

    private static void deleteFeedback(Context ctx, FeedbackDAO feedbackDAO) {
        int id = Integer.parseInt(ctx.pathParam("id"));
        if (feedbackDAO.deleteFeedback(id)) {
            ctx.json(Map.of("success", true));
        } else {
            ctx.status(404).json(Map.of("success", false, "message", "Feedback not found."));
        }
    }

    private static void getAverageRating(Context ctx, FeedbackDAO feedbackDAO) {
        String category = ctx.queryParam("category");
        if (category == null) {
            ctx.status(400).json(Map.of("success", false, "message", "Category query parameter required."));
            return;
        }
        double average = feedbackDAO.averageRatingByCategory(category);
        ctx.json(Map.of("success", true, "category", category, "average", average));
    }

    private static void loginAdmin(Context ctx, AdminDAO adminDAO) {
        Map<String, String> payload = ctx.bodyAsClass(Map.class);
        String username = payload.get("username");
        String password = payload.get("password");
        if (adminDAO.loginAdmin(username, password)) {
            ctx.json(Map.of("success", true));
        } else {
            ctx.status(401).json(Map.of("success", false, "message", "Invalid admin credentials."));
        }
    }
}
