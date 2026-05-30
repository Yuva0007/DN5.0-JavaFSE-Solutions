/**
 * Exercise 33: Transaction Handling in JDBC
 * Objective: Use JDBC transactions.
 * 
 * Simulates a money transfer between two accounts with rollback on failure.
 */
import java.sql.*;

public class TransactionHandling {
    
    private static final String DB_URL = "jdbc:sqlite:transactions.db";
    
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
    
    private void createAccountTable() throws SQLException {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            
            String sql = "CREATE TABLE IF NOT EXISTS accounts(" +
                    "account_id INTEGER PRIMARY KEY," +
                    "holder_name TEXT NOT NULL," +
                    "balance REAL NOT NULL)";
            
            stmt.execute(sql);
            System.out.println("✓ Table 'accounts' created or already exists");
        }
    }
    
    private void initializeAccounts() throws SQLException {
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(
                     "INSERT OR IGNORE INTO accounts (account_id, holder_name, balance) VALUES (?, ?, ?)")) {
            
            pstmt.setInt(1, 1);
            pstmt.setString(2, "Alice");
            pstmt.setDouble(3, 1000);
            pstmt.executeUpdate();
            
            pstmt.setInt(1, 2);
            pstmt.setString(2, "Bob");
            pstmt.setDouble(3, 500);
            pstmt.executeUpdate();
            
            System.out.println("✓ Accounts initialized");
        }
    }
    
    private void displayAccounts() throws SQLException {
        System.out.println("\n--- Current Account Balances ---");
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM accounts")) {
            
            while (rs.next()) {
                System.out.printf("Account %d: %s - $%.2f\n",
                    rs.getInt("account_id"),
                    rs.getString("holder_name"),
                    rs.getDouble("balance"));
            }
        }
    }
    
    private void transferMoney(int fromAccountId, int toAccountId, double amount) {
        System.out.println("\n--- Transfer: $" + amount + " from Account " + fromAccountId + 
                          " to Account " + toAccountId + " ---");
        
        Connection conn = null;
        try {
            conn = getConnection();
            
            // Disable autocommit for transaction
            conn.setAutoCommit(false);
            System.out.println("✓ Transaction started");
            
            // Check balance in source account
            double sourceBalance = getBalance(conn, fromAccountId);
            if (sourceBalance < amount) {
                throw new SQLException("Insufficient funds. Available: $" + sourceBalance);
            }
            
            // Debit from source account
            String updateSource = "UPDATE accounts SET balance = balance - ? WHERE account_id = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(updateSource)) {
                pstmt.setDouble(1, amount);
                pstmt.setInt(2, fromAccountId);
                pstmt.executeUpdate();
                System.out.println("✓ Debited $" + amount + " from Account " + fromAccountId);
            }
            
            // Credit to destination account
            String updateDest = "UPDATE accounts SET balance = balance + ? WHERE account_id = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(updateDest)) {
                pstmt.setDouble(1, amount);
                pstmt.setInt(2, toAccountId);
                pstmt.executeUpdate();
                System.out.println("✓ Credited $" + amount + " to Account " + toAccountId);
            }
            
            // Commit transaction
            conn.commit();
            System.out.println("✓ Transaction committed successfully");
            
        } catch (SQLException e) {
            System.out.println("✗ Error: " + e.getMessage());
            
            if (conn != null) {
                try {
                    conn.rollback();
                    System.out.println("✓ Transaction rolled back");
                } catch (SQLException rollbackEx) {
                    System.out.println("✗ Rollback failed: " + rollbackEx.getMessage());
                }
            }
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    System.out.println("Error closing connection: " + e.getMessage());
                }
            }
        }
    }
    
    private double getBalance(Connection conn, int accountId) throws SQLException {
        String sql = "SELECT balance FROM accounts WHERE account_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, accountId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getDouble("balance");
            }
            throw new SQLException("Account not found");
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Transaction Handling Example ===\n");
        
        TransactionHandling app = new TransactionHandling();
        
        try {
            // Setup
            app.createAccountTable();
            app.initializeAccounts();
            app.displayAccounts();
            
            // Test 1: Successful transfer
            app.transferMoney(1, 2, 200);
            app.displayAccounts();
            
            // Test 2: Failed transfer (insufficient funds) - should rollback
            app.transferMoney(2, 1, 1000);
            app.displayAccounts();
            
            // Test 3: Another successful transfer
            app.transferMoney(1, 2, 150);
            app.displayAccounts();
            
            System.out.println("\n=== Transaction Benefits ===");
            System.out.println("1. ATOMICITY: All or nothing - either all updates succeed or all rollback");
            System.out.println("2. CONSISTENCY: Database remains in valid state");
            System.out.println("3. ISOLATION: Concurrent transactions don't interfere");
            System.out.println("4. DURABILITY: Committed data persists even if system fails");
            System.out.println("5. DATA INTEGRITY: Prevents partial updates (e.g., debited but not credited)");
            
        } catch (SQLException e) {
            System.out.println("Fatal error: " + e.getMessage());
        }
    }
}
