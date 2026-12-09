import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class StudentCRUDApp extends Frame implements ActionListener {
   
    Panel buttonPanel, formPanel;
    Button createBtn, updateBtn, deleteBtn, clearBtn, searchBtn;
    TextField idField, nameField, courseField, marksField;
    Label statusLabel;

    String url = "jdbc:mysql://localhost:3306/school_db";
    String user = "root";
    String password = "Sweta";

    public StudentCRUDApp() {
        setTitle("Student Management - Pure AWT CRUD");
        setSize(550, 400);
        setLayout(new BorderLayout(10, 10));

        buttonPanel = new Panel(new FlowLayout());
        createBtn = new Button("Create");
        searchBtn = new Button("Search");
        updateBtn = new Button("Update");
        deleteBtn = new Button("Delete");
        clearBtn  = new Button("Clear");

     
        Button[] buttons = {createBtn, searchBtn, updateBtn, deleteBtn, clearBtn};
        for (Button btn : buttons) {
            buttonPanel.add(btn);
            btn.addActionListener(this);
        }
        add(buttonPanel, BorderLayout.NORTH);

        formPanel = new Panel(new GridLayout(4, 2, 10, 15));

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

        statusLabel = new Label("Status: Ready");
        add(statusLabel, BorderLayout.SOUTH);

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

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == createBtn) {
            createStudent();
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
        
        int id = Integer.parseInt(idField.getText().trim());
        String name = nameField.getText().trim();
        String course = courseField.getText().trim();
        int marks = Integer.parseInt(marksField.getText().trim());

        String sql = "INSERT INTO students (id, name, course, marks) VALUES (?, ?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);
            pst.setString(2, name);
            pst.setString(3, course);
            pst.setInt(4, marks);

            int rows = pst.executeUpdate();
            if (rows > 0) {
                statusLabel.setText("Status: Student added successfully!");
            }
        } catch (Exception ex) {
            statusLabel.setText("Error: " + ex.getMessage());
        }
    }

    private void searchStudent() {
        int id = Integer.parseInt(idField.getText().trim());
        String sql = "SELECT * FROM students WHERE id = ?";

        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery(); // executeQuery is used for SELECT

            if (rs.next()) {
                // Fill the text boxes with data found in the database
                nameField.setText(rs.getString("name"));
                courseField.setText(rs.getString("course"));
                marksField.setText(String.valueOf(rs.getInt("marks")));
                statusLabel.setText("Status: Student found!");
            } else {
                statusLabel.setText("Status: No student found with ID " + id);
            }
        } catch (Exception ex) {
            statusLabel.setText("Error: " + ex.getMessage());
        }
    }

    private void updateStudent() {
        int id = Integer.parseInt(idField.getText().trim());
        String name = nameField.getText().trim();
        String course = courseField.getText().trim();
        int marks = Integer.parseInt(marksField.getText().trim());

        String sql = "UPDATE students SET name = ?, course = ?, marks = ? WHERE id = ?";

        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, name);
            pst.setString(2, course);
            pst.setInt(3, marks);
            pst.setInt(4, id);

            int rows = pst.executeUpdate();
            if (rows > 0) {
                statusLabel.setText("Status: Student updated successfully!");
            } else {
                statusLabel.setText("Status: ID not found to update.");
            }
        } catch (Exception ex) {
            statusLabel.setText("Error: " + ex.getMessage());
        }
    }

    private void deleteStudent() {
        int id = Integer.parseInt(idField.getText().trim());
        String sql = "DELETE FROM students WHERE id = ?";

        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);

            int rows = pst.executeUpdate();
            if (rows > 0) {
                clearFields();
                statusLabel.setText("Status: Student deleted!");
            } else {
                statusLabel.setText("Status: ID not found to delete.");
            }
        } catch (Exception ex) {
            statusLabel.setText("Error: " + ex.getMessage());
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