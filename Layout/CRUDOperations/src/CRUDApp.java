
import java.awt.event.ActionEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.awt.*;
import javax.swing.*;
import java.sql.*;

public class CRUDApp extends JFrame  {
    JToolBar toolBar;
    
    JButton  createButton, updateButton, deleteButton, clearButton, searchButton;
    JTextField idField, nameField, courseField, marksField;
    JLabel statusLabel;

    String url = "jdbc:mysql://localhost:3306/studentdb";
    String user = "root";
    String password = "Sweta";


    public CRUDApp(){
        setTitle("Student Create, Update, Delete, Search ,and Delete Operations");
        setSize(470, 580);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        toolBar = new JToolBar();

        Icon addIcon = UIManager.getIcon("FileView.fileIcon");
        Icon updateIcon = UIManager.getIcon("FileView.floppyDriveIcon");
        Icon deleteIcon = UIManager.getIcon("OptionPane.errorIcon");
        Icon clearIcon = UIManager.getIcon("FileChooser.newFolderIcon");
        Icon searchIcon = UIManager.getIcon("FileView.directoryIcon");

        createButton = new JButton("Create Student", addIcon);
        updateButton = new JButton("Update Student", updateIcon);
        deleteButton = new JButton("Delete Student", deleteIcon);
        clearButton = new JButton("Remove Details", clearIcon);
        searchButton = new JButton("Find By ID", searchIcon);

        createButton.setVerticalTextPosition(SwingConstants.BOTTOM);
        createButton.setHorizontalTextPosition(SwingConstants.CENTER);
        
        updateButton.setVerticalTextPosition(SwingConstants.BOTTOM);
        updateButton.setHorizontalTextPosition(SwingConstants.CENTER);

        deleteButton.setVerticalTextPosition(SwingConstants.BOTTOM);
        deleteButton.setHorizontalTextPosition(SwingConstants.CENTER);

        clearButton.setVerticalTextPosition(SwingConstants.BOTTOM);
        clearButton.setHorizontalTextPosition(SwingConstants.CENTER);

        searchButton.setVerticalTextPosition(SwingConstants.BOTTOM);
        searchButton.setHorizontalTextPosition(SwingConstants.CENTER);

        toolBar.add(createButton);
        toolBar.add(updateButton);
        toolBar.add(deleteButton);
        toolBar.add(clearButton);
        toolBar.add(searchButton);

        add(toolBar, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 15));

        JLabel idLabel = new JLabel("Student ID:");
        idField = new JTextField();

        JLabel nameLabel = new JLabel("Student Name:");
        nameField = new JTextField();

        JLabel courseLabel = new JLabel("Course:");
        courseField = new JTextField();

        JLabel marksLabel = new JLabel("Marks:");
        marksField = new JTextField();

        formPanel.add(idLabel);
        formPanel.add(idField);

        formPanel.add(nameLabel);
        formPanel.add(nameField);

        formPanel.add(courseLabel);
        formPanel.add(courseField);

        formPanel.add(marksLabel);
        formPanel.add(marksField);

        add(formPanel, BorderLayout.CENTER);

        statusLabel = new JLabel(" Ready. Enter student details and click an icon above.");
        add(statusLabel, BorderLayout.SOUTH);

        setVisible(true);
    }
   
    public void addActionListener(ActionEvent e){
        Object src = e.getSource();
        if(src == clearButton){
            clearFields();
            statusLabel.setText(" Form details removed.");
        }else if(src == createButton){
                    String sql = "INSERT INTO students (id, name, course, marks) VALUES (?, ?, ?, ?)";

                    try (Connection conn = .getConnection();
                    PreparedStatement stmt = conn.prepareStatement(sql)) {

                    stmt.setString(1, id);
                    stmt.setInt(2, name);
                    stmt.setInt(3, course);
                    stmt.setString(4, marks);

                    int rows = stmt.executeUpdate();
                    System.out.println(rows + " student inserted successfully.");

                } catch (Exception e) {
                    e.printStackTrace();
                }
            
        }else if(src == updateButton){
            String sql = "UPDATE students SET name, course, marks = ? WHERE id = ?";

        try (Connection conn = .getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

                stmt.setString(1, id);
                stmt.setInt(2, name);
                stmt.setInt(3, course);
                stmt.setString(4, marks)

                int rows = stmt.executeUpdate();
                System.out.println(rows + " student updated successfully.");

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        }else if(src == deleteButton){
            String sql = "DELETE FROM students WHERE id = ?";

        try (Connection conn = .getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

                stmt.setInt(1, id);

                int rows = stmt.executeUpdate();
                System.out.println(rows + " student deleted successfully.");

            } catch (Exception e) {
                e.printStackTrace();
            }
            
            
        }else if(src == searchButton){
            String sql = "SELECT * FROM students";

        try (Connection conn = .getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | " +
                                   rs.getString("name") + " | " +
                                   rs.getInt("course") + " | " +
                                   rs.getString("marks"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    public void clearFields() {
        idField.setText("");
        nameField.setText("");
        courseField.setText("");
        marksField.setText("");
    }

    


    public static void main(String[] args) throws Exception {
       
        new CRUDApp();
        
    }
}
