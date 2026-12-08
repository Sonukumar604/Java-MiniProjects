import java.sql.*;

public class SelectExample {

    public static void main(String[] args) {

        // Step 1: Load JDBC Driver
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Establish Connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/javadb",
                    "root",
                    "");

            System.out.println("Database Connected Successfully!");

            // Step 3: Create Statement
            Statement stmt = con.createStatement();

            // Step 4: Execute SQL Query
            String query = "SELECT id, name, password, course FROM javauser";

            ResultSet rs = stmt.executeQuery(query);

            // Step 5: Display Records
            System.out.println("------------------------------------------");
            System.out.println("ID\tName\tPassword\tCourse");
            System.out.println("------------------------------------------");

            while (rs.next()) {

                int id = rs.getInt("id");
                String name = rs.getString("name");
                String password = rs.getString("password");
                String course = rs.getString("course");

                System.out.println(
                        id + "\t" + name + "\t"
                        + password + "\t" + course);
            }

            // Step 6: Close Resources
            rs.close();
            stmt.close();
            con.close();

            System.out.println("------------------------------------------");
            System.out.println("Connection Closed!");

        } catch (ClassNotFoundException e) {

            System.out.println("JDBC Driver Not Found: " + e.getMessage());

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());
        }
    }
}