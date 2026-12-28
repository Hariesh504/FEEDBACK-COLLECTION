package model;

public class Feedback {

    private int feedbackId;
    private int userId;
    private String category;
    private int rating;
    private String comments;
    private String userName;

    public Feedback() {
    }

    public Feedback(int feedbackId, int userId, String category, int rating, String comments, String userName) {
        this.feedbackId = feedbackId;
        this.userId = userId;
        this.category = category;
        this.rating = rating;
        this.comments = comments;
        this.userName = userName;
    }

    public Feedback(int userId, String category, int rating, String comments) {
        this.userId = userId;
        this.category = category;
        this.rating = rating;
        this.comments = comments;
    }

    public int getFeedbackId() {
        return feedbackId;
    }

    public int getUserId() {
        return userId;
    }

    public String getCategory() {
        return category;
    }

    public int getRating() {
        return rating;
    }

    public String getComments() {
        return comments;
    }

    public String getUserName() {
        return userName;
    }

    public void setFeedbackId(int feedbackId) {
        this.feedbackId = feedbackId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }
}
