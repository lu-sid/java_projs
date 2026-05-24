package service;

import db.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ProgressService {

    public void addWeight(
            int userId,
            double weight
    ) {

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement pst =
                    con.prepareStatement(
                            "INSERT INTO progress(user_id,weight) VALUES(?,?)"
                    );

            pst.setInt(1, userId);

            pst.setDouble(2, weight);

            pst.executeUpdate();

        } catch(Exception e) {

            e.printStackTrace();
        }
    }

    public List<double[]> getWeightHistory(int userId) {

        List<double[]> list =
                new ArrayList<>();

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement pst =
                    con.prepareStatement(
                            "SELECT weight FROM progress WHERE user_id=? ORDER BY id"
                    );

            pst.setInt(1, userId);

            ResultSet rs =
                    pst.executeQuery();

            while(rs.next()) {

                list.add(new double[] {
                        rs.getDouble("weight")
                });
            }

        } catch(Exception e) {

            e.printStackTrace();
        }

        return list;
    }
}