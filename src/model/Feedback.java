package model;

public class Feedback {

    private int feedbackId;
    private int userId;
    private String category;
    private int rating;
    private String comments;

    public Feedback(int feedbackId,
                    int userId,
                    String category,
                    int rating,
                    String comments) {

        this.feedbackId = feedbackId;
        this.userId = userId;
        this.category = category;
        this.rating = rating;
        this.comments = comments;
    }

    public Feedback(int userId,
                    String category,
                    int rating,
                    String comments) {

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

    @Override
    public String toString() {

        return feedbackId + " | " +
               category + " | " +
               rating + " | " +
               comments;
    }
}