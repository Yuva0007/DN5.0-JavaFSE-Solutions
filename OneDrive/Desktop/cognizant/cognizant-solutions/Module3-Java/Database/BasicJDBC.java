/**
 * Exercise 31: Basic JDBC Connection
 * Objective: Connect Java with a relational database.
 * 
 * Connects to a local SQLite database and retrieves data.
 * 
 * Prerequisites:
 * 1. Download SQLite JDBC driver: https://github.com/xerial/sqlite-jdbc
 * 2. Add to classpath or include in your project
 * 
 * For Maven, add to pom.xml:
 * <dependency>
 *     <groupId>org.xerial</groupId>
 *     <artifactId>sqlite-jdbc</artifactId>
 *     <version>3.43.0.0</version>
 * </dependency>
 */
import java.sql.*;

public class BasicJDBC {
    
    // SQLite database URL
    private static final String DB_URL = "jdbc:sqlite:students.db";
    
    public static void main(String[] args) {
        System.out.println("=== JDBC Connection Example ===\n");
        
        try {
            // Load JDBC driver
            Class.forName("org.sqlite.JDBC");
            System.out.println("✓ SQLite JDBC Driver loaded successfully");
            
            // Create connection
            Connection connection = DriverManager.getConnection(DB_URL);
            System.out.println("✓ Connected to SQLite database\n");
            
            // Create table if it doesn't exist
            createTable(connection);
            
            // Insert sample data
            insertSampleData(connection);
            
            // Query the database
            queryStudents(connection);
            
            // Close connection
            connection.close();
            System.out.println("\n✓ Connection closed");
            
        } catch (ClassNotFoundException e) {
            System.out.println("✗ JDBC Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("✗ Database error: " + e.getMessage());
        }
    }
    
    private static void createTable(Connection connection) throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS students(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT NOT NULL," +
                "email TEXT NOT NULL," +
                "age INTEGER," +
                "gpa REAL)";
        
        Statement statement = connection.createStatement();
        statement.execute(sql);
        statement.close();
        System.out.println("✓ Table 'students' created or already exists");
    }
    
    private static void insertSampleData(Connection connection) throws SQLException {
        String sql = "INSERT INTO students (name, email, age, gpa) VALUES (?, ?, ?, ?)";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, "Alice Johnson");
            pstmt.setString(2, "alice@example.com");
            pstmt.setInt(3, 20);
            pstmt.setDouble(4, 3.8);
            pstmt.executeUpdate();
            
            pstmt.setString(1, "Bob Smith");
            pstmt.setString(2, "bob@example.com");
            pstmt.setInt(3, 21);
            pstmt.setDouble(4, 3.5);
            pstmt.executeUpdate();
            
            pstmt.setString(1, "Charlie Brown");
            pstmt.setString(2, "charlie@example.com");
            pstmt.setInt(3, 19);
            pstmt.setDouble(4, 3.9);
            pstmt.executeUpdate();
        }
        System.out.println("✓ Sample data inserted");
    }
    
    private static void queryStudents(Connection connection) throws SQLException {
        String sql = "SELECT id, name, email, age, gpa FROM students";
        
        System.out.println("\n--- Student Records ---");
        System.out.println(String.format("%-4s %-20s %-25s %-5s %-5s", "ID", "Name", "Email", "Age", "GPA"));
        System.out.println("-------------------------------------------------------------------------------------");
        
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                String email = resultSet.getString("email");
                int age = resultSet.getInt("age");
                double gpa = resultSet.getDouble("gpa");
                
                System.out.println(String.format("%-4d %-20s %-25s %-5d %-5.1f", 
                                               id, name, email, age, gpa));
            }
        }
    }
}
