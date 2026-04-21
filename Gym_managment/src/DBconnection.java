import java.sql.*;

public class DBconnection {
    static final String URL = "jdbc:mysql://localhost:3306/gym_managment";
    static final String USER = "root";
    static final String PASS = "dbms";

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}