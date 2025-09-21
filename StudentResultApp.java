import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class StudentResultApp {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Student Result Analyzer");
        frame.setSize(500, 500);
        frame.setLayout(new GridLayout(9, 2));

        JLabel l1 = new JLabel("Name:");
        JTextField t1 = new JTextField();
        JLabel l2 = new JLabel("Roll No:");
        JTextField t2 = new JTextField();
        JLabel l3 = new JLabel("Subject 1:");
        JTextField t3 = new JTextField();
        JLabel l4 = new JLabel("Subject 2:");
        JTextField t4 = new JTextField();
        JLabel l5 = new JLabel("Subject 3:");
        JTextField t5 = new JTextField();

        JButton submit = new JButton("Submit");
        JButton view = new JButton("View Results");

        submit.addActionListener(e -> {
            try {
                String name = t1.getText();
                String roll = t2.getText();
                int s1 = Integer.parseInt(t3.getText());
                int s2 = Integer.parseInt(t4.getText());
                int s3 = Integer.parseInt(t5.getText());

                Student st = new Student(name, roll, s1, s2, s3);
                StudentDAO.insertStudent(st);

                JOptionPane.showMessageDialog(frame,
                    "Result Saved!\nTotal: " + st.getTotal() +
                    "\nPercentage: " + st.getPercentage() +
                    "\nGrade: " + st.getGrade());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            }
        });

        view.addActionListener(e -> {
            try {
                List<Student> list = StudentDAO.getAllStudents();
                String[] columns = {"Name", "Roll No", "Subject1", "Subject2", "Subject3", "Total", "Percentage", "Grade"};
                Object[][] data = new Object[list.size()][8];

                for (int i = 0; i < list.size(); i++) {
                    Student s = list.get(i);
                    data[i][0] = s.getName();
                    data[i][1] = s.getRollNo();
                    data[i][2] = s.getSub1();
                    data[i][3] = s.getSub2();
                    data[i][4] = s.getSub3();
                    data[i][5] = s.getTotal();
                    data[i][6] = s.getPercentage();
                    data[i][7] = s.getGrade();
                }

                JTable table = new JTable(data, columns);
                JScrollPane sp = new JScrollPane(table);

                JFrame resultFrame = new JFrame("All Student Results");
                resultFrame.setSize(600, 400);
                resultFrame.add(sp);
                resultFrame.setVisible(true);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            }
        });

        frame.add(l1); frame.add(t1);
        frame.add(l2); frame.add(t2);
        frame.add(l3); frame.add(t3);
        frame.add(l4); frame.add(t4);
        frame.add(l5); frame.add(t5);
        frame.add(submit);
        frame.add(view);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
