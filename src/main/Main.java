package main;

import dao.FeedbackDAO;
import model.Feedback;

public class Main {

    public static void main(String[] args) {

        Feedback feedback =
                new Feedback(
                        1,
                        "Service",
                        5,
                        "Great experience overall"
                );

        FeedbackDAO dao =
                new FeedbackDAO();

        boolean result =
                dao.submitFeedback(
                        feedback
                );

        if(result) {

            System.out.println(
                    "Feedback Submitted Successfully"
            );

        } else {

            System.out.println(
                    "Failed"
            );
        }
    }
}