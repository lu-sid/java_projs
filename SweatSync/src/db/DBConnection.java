package db;
import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        try {

            Connection con = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/sweatsync",
    "root",
    "SiddhiShetye@2773"
);

            System.out.println("Connected Successfully!");

            return con;

        } catch (Exception e) {

            System.out.println(e);

            return null;
        }
    }
}