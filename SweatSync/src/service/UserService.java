package service;

import db.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserService {

    // REGISTER
    public boolean register(String username, String password) {

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement pst =
                    con.prepareStatement(
                            "INSERT INTO users(username,password) VALUES(?,?)"
                    );

            pst.setString(1, username);

            pst.setString(2, password);

            int rows =
                    pst.executeUpdate();

            return rows > 0;

        } catch(Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    // LOGIN
    public int login(String username, String password) {

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement pst =
                    con.prepareStatement(
                            "SELECT * FROM users WHERE username=? AND password=?"
                    );

            pst.setString(1, username);

            pst.setString(2, password);

            ResultSet rs =
                    pst.executeQuery();

            if(rs.next()) {

                return rs.getInt("id");
            }

        } catch(Exception e) {

            e.printStackTrace();
        }

        return -1;
    }
}