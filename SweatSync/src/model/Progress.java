package model;

import java.sql.Date;

public class Progress {

    private int userId;

    private double weight;

    private Date date;

    // CONSTRUCTOR
    public Progress(
            int userId,
            double weight,
            Date date
    ) {

        this.userId = userId;

        this.weight = weight;

        this.date = date;
    }

    // GETTERS
    public int getUserId() {
        return userId;
    }

    public double getWeight() {
        return weight;
    }

    public Date getDate() {
        return date;
    }

    // SETTERS
    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public void setDate(Date date) {
        this.date = date;
    }
}