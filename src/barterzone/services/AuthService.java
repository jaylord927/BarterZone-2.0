package barterzone.services;

import barterzone.database.DatabaseConnection;
import barterzone.models.Trader;
import barterzone.models.Admin;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public class AuthService {
    private final DatabaseConnection dbConnection;
    
    public AuthService() {
        this.dbConnection = DatabaseConnection.getInstance();
    }
    
    public Trader authenticateTrader(String username, String password) throws SQLException {
        String hashedPassword = DatabaseConnection.hashPassword(password);
        String sql = "SELECT * FROM tbl_trader WHERE tbl_Username = ? AND tbl_Password = ?";
        
        List<Map<String, Object>> results = dbConnection.executeQuery(sql, username, hashedPassword);
        
        if (results.isEmpty()) {
            return null;
        }
        
        Map<String, Object> row = results.get(0);
        Trader trader = new Trader();
        trader.setId((Integer) row.get("trader_id"));
        trader.setUsername((String) row.get("tbl_Username"));
        trader.setPassword((String) row.get("tbl_Password"));
        trader.setFullName((String) row.get("tbl_FullName"));
        trader.setEmail((String) row.get("tbl_Email"));
        trader.setContact((String) row.get("tbl_Contact"));
        trader.setLocation((String) row.get("tbl_Location"));
        trader.setStatus((String) row.get("tbl_Status"));
        
        return trader;
    }
    
    public Admin authenticateAdmin(String username, String password) throws SQLException {
        String sql = "SELECT * FROM tbl_admin WHERE admin_username = ? AND admin_password = ?";
        
        List<Map<String, Object>> results = dbConnection.executeQuery(sql, username, password);
        
        if (results.isEmpty()) {
            return null;
        }
        
        Map<String, Object> row = results.get(0);
        Admin admin = new Admin();
        admin.setId((Integer) row.get("admin_id"));
        admin.setUsername((String) row.get("admin_username"));
        admin.setPassword((String) row.get("admin_password"));
        
        return admin;
    }
    
    public boolean registerTrader(String username, String password, String fullName, 
                                  String email, String contact, String location) throws SQLException {
        String hashedPassword = DatabaseConnection.hashPassword(password);
        String sql = "INSERT INTO tbl_trader (tbl_Username, tbl_Password, tbl_FullName, " +
                     "tbl_Email, tbl_Contact, tbl_Location, tbl_Status) VALUES (?, ?, ?, ?, ?, ?, 'pending')";
        
        int affectedRows = dbConnection.executeUpdate(sql, username, hashedPassword, 
                                                     fullName, email, contact, location);
        return affectedRows > 0;
    }
    
    public boolean isUsernameTaken(String username) throws SQLException {
        String sql = "SELECT COUNT(*) as count FROM tbl_trader WHERE tbl_Username = ?";
        List<Map<String, Object>> results = dbConnection.executeQuery(sql, username);
        
        if (!results.isEmpty()) {
            return ((Number) results.get(0).get("count")).intValue() > 0;
        }
        return false;
    }
}