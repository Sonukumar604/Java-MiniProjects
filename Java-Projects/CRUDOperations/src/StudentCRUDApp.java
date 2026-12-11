import java.sql.*;
import javax.swing.*;
import java.awt.*;

class StudentDemo extends JFrame {
    JTextField tName, tCourse, tMarks, tId;
    JTextArea area;

    String url = "jdbc:mysql://localhost:3306/school_db";
    String user = "root";
    String password = "Sweta";

    StudentDemo() {
        setTitle("Student CRUD - GridBag");
        setSize(620, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton bCreate = new JButton("CREATE");
        JButton bRead = new JButton("READ");
        JButton bSearch = new JButton("SEARCH");
        JButton bUpdate = new JButton("UPDATE");
        JButton bDelete = new JButton("DELETE");
        JButton bclear = new JButton("Clear");

        buttonPanel.add(bCreate);
        buttonPanel.add(bRead);
        
        buttonPanel.add(bSearch);
        buttonPanel.add(bUpdate);
        buttonPanel.add(bDelete);
        buttonPanel.add(bclear);

        add(buttonPanel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 12));

        formPanel.add(new JLabel("ID:"));
        tId = new JTextField(20);
        formPanel.add(tId);
        formPanel.add(new JLabel("Name:"));
        tName = new JTextField(20);
        formPanel.add(tName);

        formPanel.add(new JLabel("Course:"));
        tCourse = new JTextField(20);
        formPanel.add(tCourse);


        formPanel.add(new JLabel("Marks:"));
        tMarks = new JTextField(20);
        formPanel.add(tMarks);

        add(formPanel, BorderLayout.CENTER);

        area = new JTextArea(10, 50);
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 13));
        add(new JScrollPane(area), BorderLayout.SOUTH);

        bCreate.addActionListener(e -> {
            try {
                int id = Integer.parseInt(tId.getText().trim());
                String name = tName.getText().trim();
                String course = tCourse.getText().trim();
                int marks = Integer.parseInt(tMarks.getText().trim());

                String sql = "INSERT INTO students(id, name, course, marks) VALUES(?,?,?,?)";
                try (Connection con = getConnection();
                     PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setInt(1, id);
                    ps.setString(2, name);
                    ps.setString(3, course);
                    ps.setInt(4, marks);

                    int rows = ps.executeUpdate();
                    if (rows > 0) {
                        area.setText("Student Added!");
                    } else {
                        area.setText("Student Not Added!");
                    }
                }
            } catch (Exception ex) {
                area.setText("" + ex);
            }
        });

        bRead.addActionListener(e -> {
            try {
                String sql = "SELECT * FROM students";
                try (Connection con = getConnection();
                     Statement st = con.createStatement();
                     ResultSet rs = st.executeQuery(sql)) {
                    area.setText("ID\tName\t\tCourse\t\tMarks\n");
                    area.append("------------------------------------------------------\n");
                    while (rs.next()) {
                        area.append(
                            rs.getInt("id") + "\t" +
                            rs.getString("name") + "\t\t" +
                            rs.getString("course") + "\t\t" +
                            rs.getInt("marks") + "\n"
                        );
                    }
                }
            } catch (Exception ex) {
                area.setText("" + ex);
            }
        });

        bSearch.addActionListener(e -> {
            try {
                int id = Integer.parseInt(tId.getText().trim());
                String sql = "SELECT * FROM students WHERE id=?";
                try (Connection con = getConnection();
                     PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setInt(1, id);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) {
                            tName.setText(rs.getString("name"));
                            tCourse.setText(rs.getString("course"));
                            tMarks.setText(String.valueOf(rs.getInt("marks")));
                            area.setText("Student Found!");
                        } else {
                            tName.setText("");
                            tCourse.setText("");
                            tMarks.setText("");
                            area.setText("No Student Found with ID: " + id);
                        }
                    }
                }
            } catch (Exception ex) {
                area.setText("" + ex);
            }
        });

        bUpdate.addActionListener(e -> {
            try {
                int id = Integer.parseInt(tId.getText().trim());
                String name = tName.getText().trim();
                String course = tCourse.getText().trim();
                int marks = Integer.parseInt(tMarks.getText().trim());

                String sql = "UPDATE students SET marks=?, name=?, course=? WHERE id=?";
                try (Connection con = getConnection();
                     PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setInt(1, marks);
                    ps.setString(2, name);
                    ps.setString(3, course);
                    ps.setInt(4, id);

                    int rows = ps.executeUpdate();
                    if (rows > 0) {
                        area.setText("Student Updated!");
                    } else {
                        area.setText("Student Not Updated! ID not found.");
                    }
                }
            } catch (Exception ex) {
                area.setText("" + ex);
            }
        });

        bDelete.addActionListener(e -> {
            try {
                int id = Integer.parseInt(tId.getText().trim());
                String sql = "DELETE FROM students WHERE id=?";
                try (Connection con = getConnection();
                     PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setInt(1, id);

                    int rows = ps.executeUpdate();
                    if (rows > 0) {
                        area.setText("Student Deleted!");
                    } else {
                        area.setText("Student Not Deleted! ID not found.");
                    }
                }
            } catch (Exception ex) {
                area.setText("" + ex);
            }
        });

        bclear.addActionListener(e -> {
            tName.setText("");
            tCourse.setText("");
            tMarks.setText("");
            tId.setText("");
            area.setText("");
        });

        setVisible(true);
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    public static void main(String[] args) {
        new StudentDemo();
    }
}