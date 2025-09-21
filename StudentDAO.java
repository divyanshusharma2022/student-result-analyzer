import java.sql.*;
import java.util.*;

public class StudentDAO {
    public static void insertStudent(Student s) throws Exception {
        Connection con = DBConnection.getConnection();
        String query = "INSERT INTO students(name, roll_no, subject1, subject2, subject3, total, percentage, grade) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement pst = con.prepareStatement(query);
        pst.setString(1, s.getName());
        pst.setString(2, s.getRollNo());
        pst.setInt(3, s.getSub1());
        pst.setInt(4, s.getSub2());
        pst.setInt(5, s.getSub3());
        pst.setInt(6, s.getTotal());
        pst.setDouble(7, s.getPercentage());
        pst.setString(8, s.getGrade());
        pst.executeUpdate();
        con.close();
    }

    public static List<Student> getAllStudents() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM students");
        
        List<Student> list = new ArrayList<>();
        while (rs.next()) {
            Student s = new Student(
                rs.getString("name"),
                rs.getString("roll_no"),
                rs.getInt("subject1"),
                rs.getInt("subject2"),
                rs.getInt("subject3")
            );
            list.add(s);
        }
        con.close();
        return list;
    }
}
