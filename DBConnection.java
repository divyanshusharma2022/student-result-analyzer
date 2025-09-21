import java.sql.*;

public class DBConnection {
    public static Connection getConnection() throws Exception {
        String url = "jdbc:mysql://localhost:3306/student_result_db";
        String user = "root";
        String pass = "password";
        return DriverManager.getConnection(url, user, pass);
    }
}
