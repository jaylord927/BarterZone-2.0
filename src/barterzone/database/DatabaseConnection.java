package barterzone.database;

import java.sql.*;
import java.util.*;

public class DatabaseConnection {
    private static final String DB_URL = "jdbc:sqlite:data/barterzone.db";
    private static DatabaseConnection instance;
    
    private DatabaseConnection() {
        initializeDatabase();
    }
    
    public static synchronized DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }
    
    public Connection getConnection() throws SQLException {
        try {
            Class.forName("org.sqlite.JDBC");
            return DriverManager.getConnection(DB_URL);
        } catch (ClassNotFoundException e) {
            throw new SQLException("SQLite JDBC driver not found", e);
        }
    }
    
    public Connection getConnectionWithWAL() throws SQLException {
        try {
            Class.forName("org.sqlite.JDBC");
            return DriverManager.getConnection(DB_URL + "?journal_mode=WAL");
        } catch (ClassNotFoundException e) {
            throw new SQLException("SQLite JDBC driver not found", e);
        }
    }
    
    private void initializeDatabase() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            
            // Create tables if they don't exist
            String[] createTables = {
                // Traders table
                "CREATE TABLE IF NOT EXISTS tbl_trader (" +
                "trader_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "tbl_Username VARCHAR(50) UNIQUE NOT NULL, " +
                "tbl_Password VARCHAR(255) NOT NULL, " +
                "tbl_FullName VARCHAR(100) NOT NULL, " +
                "tbl_Email VARCHAR(100) NOT NULL, " +
                "tbl_Contact VARCHAR(20) NOT NULL, " +
                "tbl_Location VARCHAR(100) NOT NULL, " +
                "tbl_Status VARCHAR(20) DEFAULT 'pending', " +
                "tbl_created TIMESTAMP DEFAULT CURRENT_TIMESTAMP)",
                
                // Admins table
                "CREATE TABLE IF NOT EXISTS tbl_admin (" +
                "admin_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "admin_username VARCHAR(50) UNIQUE NOT NULL, " +
                "admin_password VARCHAR(255) NOT NULL)",
                
                // Items table
                "CREATE TABLE IF NOT EXISTS tbl_items (" +
                "items_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "item_Name VARCHAR(100) NOT NULL, " +
                "item_Brand VARCHAR(50), " +
                "item_Condition VARCHAR(50), " +
                "item_Date VARCHAR(50), " +
                "item_Description TEXT, " +
                "trader_id INTEGER NOT NULL, " +
                "FOREIGN KEY (trader_id) REFERENCES tbl_trader(trader_id) ON DELETE CASCADE)",
                
                // Trades table
                "CREATE TABLE IF NOT EXISTS tbl_trade (" +
                "trade_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "offer_trader_id INTEGER NOT NULL, " +
                "target_trader_id INTEGER NOT NULL, " +
                "offer_item_id INTEGER NOT NULL, " +
                "target_item_id INTEGER NOT NULL, " +
                "trade_status VARCHAR(50) DEFAULT 'pending', " +
                "trade_DateRequest TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                "FOREIGN KEY (offer_trader_id) REFERENCES tbl_trader(trader_id), " +
                "FOREIGN KEY (target_trader_id) REFERENCES tbl_trader(trader_id), " +
                "FOREIGN KEY (offer_item_id) REFERENCES tbl_items(items_id), " +
                "FOREIGN KEY (target_item_id) REFERENCES tbl_items(items_id))",
                
                // Reports table
                "CREATE TABLE IF NOT EXISTS tbl_reports (" +
                "report_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "reporter_id INTEGER NOT NULL, " +
                "reported_trader_id INTEGER NOT NULL, " +
                "report_reason VARCHAR(100) NOT NULL, " +
                "report_description TEXT, " +
                "report_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                "report_status VARCHAR(50) DEFAULT 'pending', " +
                "admin_notes TEXT, " +
                "resolved_date TIMESTAMP, " +
                "FOREIGN KEY (reporter_id) REFERENCES tbl_trader(trader_id), " +
                "FOREIGN KEY (reported_trader_id) REFERENCES tbl_trader(trader_id))",
                
                // Announcements table
                "CREATE TABLE IF NOT EXISTS tbl_announcement (" +
                "announcement_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "admin_id INTEGER NOT NULL, " +
                "title VARCHAR(200) NOT NULL, " +
                "message TEXT NOT NULL, " +
                "announcement_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                "is_active BOOLEAN DEFAULT 1, " +
                "FOREIGN KEY (admin_id) REFERENCES tbl_admin(admin_id))",
                
                // Trade messages table
                "CREATE TABLE IF NOT EXISTS tbl_trade_messages (" +
                "message_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "trade_id INTEGER, " +
                "sender_id INTEGER NOT NULL, " +
                "receiver_id INTEGER NOT NULL, " +
                "message_text TEXT NOT NULL, " +
                "message_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                "FOREIGN KEY (trade_id) REFERENCES tbl_trade(trade_id), " +
                "FOREIGN KEY (sender_id) REFERENCES tbl_trader(trader_id), " +
                "FOREIGN KEY (receiver_id) REFERENCES tbl_trader(trader_id))",
                
                // Trade history table
                "CREATE TABLE IF NOT EXISTS tbl_trade_history (" +
                "history_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "trade_id INTEGER NOT NULL, " +
                "offer_trader_id INTEGER NOT NULL, " +
                "target_trader_id INTEGER NOT NULL, " +
                "offer_item_id INTEGER NOT NULL, " +
                "target_item_id INTEGER NOT NULL, " +
                "trade_status VARCHAR(50) NOT NULL, " +
                "trade_DateRequest TIMESTAMP, " +
                "trade_DateCompleted TIMESTAMP DEFAULT CURRENT_TIMESTAMP)",
                
                // Manage Respond table
                "CREATE TABLE IF NOT EXISTS tbl_ManageRespond (" +
                "respond_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "trade_id INTEGER NOT NULL, " +
                "trader_id INTEGER NOT NULL, " +
                "exchange_method VARCHAR(20), " +
                "exchange_method_agreed BOOLEAN DEFAULT 0, " +
                "my_delivery_address TEXT, " +
                "my_courier_service VARCHAR(100), " +
                "expected_delivery_date VARCHAR(50), " +
                "my_tracking_number VARCHAR(100), " +
                "meetup_location TEXT, " +
                "meetup_date VARCHAR(50), " +
                "meetup_time VARCHAR(50), " +
                "contact_person VARCHAR(100), " +
                "contact_number VARCHAR(20), " +
                "special_instructions TEXT, " +
                "details_confirmed BOOLEAN DEFAULT 0, " +
                "item_received BOOLEAN DEFAULT 0, " +
                "FOREIGN KEY (trade_id) REFERENCES tbl_trade(trade_id), " +
                "FOREIGN KEY (trader_id) REFERENCES tbl_trader(trader_id))"
            };
            
            for (String sql : createTables) {
                stmt.execute(sql);
            }
            
            // Ensure default admin exists
            String checkAdmin = "SELECT COUNT(*) FROM tbl_admin WHERE admin_username = 'admin'";
            ResultSet rs = stmt.executeQuery(checkAdmin);
            if (rs.next() && rs.getInt(1) == 0) {
                String insertAdmin = "INSERT INTO tbl_admin (admin_username, admin_password) VALUES ('admin', 'jaylord')";
                stmt.execute(insertAdmin);
            }
            
        } catch (SQLException e) {
            System.err.println("Error initializing database: " + e.getMessage());
        }
    }
    
    // CRUD operations
    public int executeUpdate(String sql, Object... params) throws SQLException {
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            setParameters(pstmt, params);
            return pstmt.executeUpdate();
        }
    }
    
    public int executeUpdateAndGetId(String sql, Object... params) throws SQLException {
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            setParameters(pstmt, params);
            pstmt.executeUpdate();
            
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }
            return -1;
        }
    }
    
    public List<Map<String, Object>> executeQuery(String sql, Object... params) throws SQLException {
        List<Map<String, Object>> results = new ArrayList<>();
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            setParameters(pstmt, params);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                ResultSetMetaData metaData = rs.getMetaData();
                int columnCount = metaData.getColumnCount();
                
                while (rs.next()) {
                    Map<String, Object> row = new HashMap<>();
                    for (int i = 1; i <= columnCount; i++) {
                        row.put(metaData.getColumnName(i), rs.getObject(i));
                    }
                    results.add(row);
                }
            }
        }
        
        return results;
    }
    
    private void setParameters(PreparedStatement pstmt, Object... params) throws SQLException {
        if (params != null) {
            for (int i = 0; i < params.length; i++) {
                pstmt.setObject(i + 1, params[i]);
            }
        }
    }
    
    public void closeResources(AutoCloseable... resources) {
        for (AutoCloseable resource : resources) {
            if (resource != null) {
                try {
                    resource.close();
                } catch (Exception e) {
                    System.err.println("Error closing resource: " + e.getMessage());
                }
            }
        }
    }
    
    // Password hashing utility
    public static String hashPassword(String password) {
        try {
            java.security.MessageDigest md = java.security.MessageDigest.getInstance("SHA-256");
            byte[] hashedBytes = md.digest(password.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashedBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (java.security.NoSuchAlgorithmException e) {
            throw new RuntimeException("Error hashing password", e);
        }
    }
}