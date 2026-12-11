import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class StudentCRUDApp extends Frame implements ActionListener {

    Panel buttonPanel, formPanel, bottomPanel;
    Button createBtn, readBtn, searchBtn, updateBtn, deleteBtn, clearBtn;
    TextField idField, nameField, courseField, marksField;
    TextArea displayArea;
    Label statusLabel;

    String url = "jdbc:mysql://localhost:3306/school_db";
    String user = "root";
    String password = "Sweta";

    public StudentCRUDApp() {
        setTitle("Student Management - Pure AWT CRUD");
        setSize(620, 500);
        setLayout(new BorderLayout(10, 10));

        buttonPanel = new Panel(new FlowLayout());
        createBtn = new Button("Create");
        readBtn = new Button("Read");
        searchBtn = new Button("Search");
        updateBtn = new Button("Update");
        deleteBtn = new Button("Delete");
        clearBtn = new Button("Clear");

        buttonPanel.add(createBtn);
        buttonPanel.add(readBtn);
        buttonPanel.add(searchBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(clearBtn);

        add(buttonPanel, BorderLayout.NORTH);

        formPanel = new Panel(new GridLayout(4, 2, 10, 12));

        formPanel.add(new Label("Student ID:"));
        idField = new TextField();
        formPanel.add(idField);

        formPanel.add(new Label("Name:"));
        nameField = new TextField();
        formPanel.add(nameField);

        formPanel.add(new Label("Course:"));
        courseField = new TextField();
        formPanel.add(courseField);

        formPanel.add(new Label("Marks:"));
        marksField = new TextField();
        formPanel.add(marksField);

        add(formPanel, BorderLayout.CENTER);

        bottomPanel = new Panel(new BorderLayout(5, 5));

        displayArea = new TextArea(10, 55);
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 13));

        statusLabel = new Label("Status: Ready");

        bottomPanel.add(displayArea, BorderLayout.CENTER);
        bottomPanel.add(statusLabel, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);

        createBtn.addActionListener(this);
        readBtn.addActionListener(this);
        searchBtn.addActionListener(this);
        updateBtn.addActionListener(this);
        deleteBtn.addActionListener(this);
        clearBtn.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
                System.exit(0);
            }
        });

        setVisible(true);
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == createBtn) {
            createStudent();
        } else if (e.getSource() == readBtn) {
            readStudent();
        } else if (e.getSource() == searchBtn) {
            searchStudent();
        } else if (e.getSource() == updateBtn) {
            updateStudent();
        } else if (e.getSource() == deleteBtn) {
            deleteStudent();
        } else if (e.getSource() == clearBtn) {
            clearFields();
        }
    }

    private void createStudent() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            String name = nameField.getText().trim();
            String course = courseField.getText().trim();
            int marks = Integer.parseInt(marksField.getText().trim());

            String sql = "INSERT INTO students (id, name, course, marks) VALUES (?, ?, ?, ?)";

            try (Connection con = getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, id);
                ps.setString(2, name);
                ps.setString(3, course);
                ps.setInt(4, marks);

                int rows = ps.executeUpdate();
                if (rows > 0) {
                    statusLabel.setText("Student created successfully! Click Read to view all.");
                    clearFields();
                }
            }
        } catch (NumberFormatException ex) {
            statusLabel.setText("Error: ID and Marks must be valid numbers.");
        } catch (SQLException ex) {
            statusLabel.setText("Database Error: " + ex.getMessage());
        }
    }

    private void readStudent() {
        String data = "ID\t\tName\t\tCourse\t\tMarks\n";
        data = data + "-------------------------------------------------------------\n";
        String sql = "SELECT * FROM students";

        try (Connection con = getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String course = rs.getString("course");
                int marks = rs.getInt("marks");
                data = data + id + "\t\t" + name + "\t\t" + course + "\t\t" + marks + "\n";
            }

            displayArea.setText(data);
            statusLabel.setText("All student records loaded.");

        } catch (Exception ex) {
            statusLabel.setText("Error: " + ex.getMessage());
        }
    }

    private void searchStudent() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            String sql = "SELECT * FROM students WHERE id = ?";

            try (Connection con = getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, id);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    nameField.setText(rs.getString("name"));
                    courseField.setText(rs.getString("course"));
                    marksField.setText(String.valueOf(rs.getInt("marks")));
                    statusLabel.setText("Student found!");
                } else {
                    nameField.setText("");
                    courseField.setText("");
                    marksField.setText("");
                    statusLabel.setText("No student found with ID: " + id);
                }
            }
        } catch (NumberFormatException ex) {
            statusLabel.setText("Error: Enter a valid numeric ID.");
        } catch (SQLException ex) {
            statusLabel.setText("Database Error: " + ex.getMessage());
        }
    }

    private void updateStudent() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            String name = nameField.getText().trim();
            String course = courseField.getText().trim();
            int marks = Integer.parseInt(marksField.getText().trim());

            String sql = "UPDATE students SET name = ?, course = ?, marks = ? WHERE id = ?";

            try (Connection con = getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, name);
                ps.setString(2, course);
                ps.setInt(3, marks);
                ps.setInt(4, id);

                int rows = ps.executeUpdate();
                if (rows > 0) {
                    statusLabel.setText("Student updated successfully! Click Read to refresh.");
                } else {
                    statusLabel.setText("No student found with ID: " + id);
                }
            }
        } catch (NumberFormatException ex) {
            statusLabel.setText("Error: ID and Marks must be valid numbers.");
        } catch (SQLException ex) {
            statusLabel.setText("Database Error: " + ex.getMessage());
        }
    }

    private void deleteStudent() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            String sql = "DELETE FROM students WHERE id = ?";

            try (Connection con = getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, id);

                int rows = ps.executeUpdate();
                if (rows > 0) {
                    clearFields();
                    statusLabel.setText("Student deleted successfully! Click Read to refresh.");
                } else {
                    statusLabel.setText("No student found with ID: " + id);
                }
            }
        } catch (NumberFormatException ex) {
            statusLabel.setText("Error: Enter a valid numeric ID.");
        } catch (SQLException ex) {
            statusLabel.setText("Database Error: " + ex.getMessage());
        }
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        courseField.setText("");
        marksField.setText("");
        statusLabel.setText("Status: Fields cleared.");
    }

    public static void main(String[] args) {
        new StudentCRUDApp();
    }
}