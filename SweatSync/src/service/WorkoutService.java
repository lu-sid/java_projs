// service/WorkoutService.java
package service;

import db.DBConnection;
import java.sql.*;

public class WorkoutService {

    public void addWorkout(int userId, String ex, int sets, int reps, int dur) {
        try (Connection con = DBConnection.getConnection()) {
            String q = "INSERT INTO workouts VALUES (NULL,?,?,?,?,?,CURDATE())";
            PreparedStatement pst = con.prepareStatement(q);
            pst.setInt(1, userId);
            pst.setString(2, ex);
            pst.setInt(3, sets);
            pst.setInt(4, reps);
            pst.setInt(5, dur);
            pst.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }
}