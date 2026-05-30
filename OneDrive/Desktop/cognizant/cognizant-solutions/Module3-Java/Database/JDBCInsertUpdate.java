/**
 * Exercise 32: Insert and Update Operations in JDBC
 * Objective: Perform insert/update SQL queries from Java.
 * 
 * Implements a StudentDAO class with CRUD operations.
 */
import java.sql.*;

class StudentDAO {
    private static final String DB_URL = "jdbc:sqlite:students.db";
    
    static {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
    
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }
    
    // CREATE: Insert a new student
    public boolean insertStudent(String name, String email, int age, double gpa) {
        String sql = "INSERT INTO students (name, email, age, gpa) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, name);
            pstmt.setString(2, email);
            pstmt.setInt(3, age);
            pstmt.setDouble(4, gpa);
            
            int rowsInserted = pstmt.executeUpdate();
            return rowsInserted > 0;
            
        } catch (SQLException e) {
            System.out.println("Insert error: " + e.getMessage());
            return false;
        }
    }
    
    // READ: Get a student by ID
    public void getStudentById(int id) {
        String sql = "SELECT * FROM students WHERE id = ?";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("GPA: " + rs.getDouble("gpa"));
            } else {
                System.out.println("Student not found with ID: " + id);
            }
            
        } catch (SQLException e) {
            System.out.println("Query error: " + e.getMessage());
        }
    }
    
    // UPDATE: Update student details
    public boolean updateStudent(int id, String name, String email, int age, double gpa) {
        String sql = "UPDATE students SET name = ?, email = ?, age = ?, gpa = ? WHERE id = ?";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, name);
            pstmt.setString(2, email);
            pstmt.setInt(3, age);
            pstmt.setDouble(4, gpa);
            pstmt.setInt(5, id);
            
            int rowsUpdated = pstmt.executeUpdate();
            return rowsUpdated > 0;
            
        } catch (SQLException e) {
            System.out.println("Update error: " + e.getMessage());
            return false;
        }
    }
    
    // DELETE: Delete a student
    public boolean deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE id = ?";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            int rowsDeleted = pstmt.executeUpdate();
            return rowsDeleted > 0;
            
        } catch (SQLException e) {
            System.out.println("Delete error: " + e.getMessage());
            return false;
        }
    }
    
    // LIST: Display all students
    public void listAllStudents() {
        String sql = "SELECT * FROM students";
        
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            System.out.println("\n--- All Students ---");
            while (rs.next()) {
                System.out.printf("ID: %d | Name: %-15s | Email: %-25s | Age: %d | GPA: %.1f\n",
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getInt("age"),
                    rs.getDouble("gpa"));
            }
            
        } catch (SQLException e) {
            System.out.println("List error: " + e.getMessage());
        }
    }
}

public class JDBCInsertUpdate {
    public static void main(String[] args) {
        System.out.println("=== JDBC Insert and Update Operations ===\n");
        
        StudentDAO dao = new StudentDAO();
        
        // Insert new students
        System.out.println("--- Inserting New Students ---");
        if (dao.insertStudent("Diana Prince", "diana@example.com", 22, 3.7)) {
            System.out.println("✓ Student Diana inserted");
        }
        if (dao.insertStudent("Eve Wilson", "eve@example.com", 20, 3.6)) {
            System.out.println("✓ Student Eve inserted");
        }
        
        // List all students
        dao.listAllStudents();
        
        // Get specific student
        System.out.println("\n--- Getting Student with ID 1 ---");
        dao.getStudentById(1);
        
        // Update a student
        System.out.println("\n--- Updating Student with ID 1 ---");
        if (dao.updateStudent(1, "Alice J. Johnson", "alicejohnson@example.com", 21, 3.9)) {
            System.out.println("✓ Student updated successfully");
            dao.getStudentById(1);
        }
        
        // List all students after update
        dao.listAllStudents();
        
        System.out.println("\n=== CRUD Operations Summary ===");
        System.out.println("C - Create (Insert): insertStudent()");
        System.out.println("R - Read (Select): getStudentById(), listAllStudents()");
        System.out.println("U - Update: updateStudent()");
        System.out.println("D - Delete: deleteStudent()");
        System.out.println("\nBenefits of PreparedStatement:");
        System.out.println("1. Prevents SQL injection");
        System.out.println("2. Better performance with multiple similar queries");
        System.out.println("3. Type safety for parameters");
    }
}
