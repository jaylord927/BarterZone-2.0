package barterzone.ui.frames;

import barterzone.services.AuthService;
import barterzone.ui.components.PlaceholderTextField;
import barterzone.ui.components.RoundedButton;
import barterzone.models.Trader;
import barterzone.models.Admin;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class LoginFrame extends JFrame {
    private PlaceholderTextField usernameField;
    private JPasswordField passwordField;
    private RoundedButton loginButton;
    private RoundedButton registerButton;
    private JLabel errorLabel;
    private Color themeColor = new Color(37, 150, 190);
    private AuthService authService;
    
    public LoginFrame() {
        authService = new AuthService();
        initComponents();
        setupFrame();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout());
        setBackground(new Color(240, 245, 249));
        
        // Title panel
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(240, 245, 249));
        JLabel titleLabel = new JLabel("BarterZone Trading System");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(themeColor);
        titlePanel.add(titleLabel);
        
        // Center panel with login form
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(new Color(240, 245, 249));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Login card
        JPanel loginCard = new JPanel();
        loginCard.setLayout(new GridBagLayout());
        loginCard.setBackground(Color.WHITE);
        loginCard.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(30, 40, 30, 40)
        ));
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        JLabel loginTitle = new JLabel("Login", SwingConstants.CENTER);
        loginTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        loginTitle.setForeground(themeColor);
        loginCard.add(loginTitle, gbc);
        
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        loginCard.add(userLabel, gbc);
        
        gbc.gridx = 1;
        usernameField = new PlaceholderTextField("Enter username");
        usernameField.setPreferredSize(new Dimension(200, 35));
        loginCard.add(usernameField, gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 2;
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        loginCard.add(passLabel, gbc);
        
        gbc.gridx = 1;
        passwordField = new JPasswordField();
        passwordField.setPreferredSize(new Dimension(200, 35));
        loginCard.add(passwordField, gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        errorLabel = new JLabel(" ", SwingConstants.CENTER);
        errorLabel.setForeground(Color.RED);
        errorLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        loginCard.add(errorLabel, gbc);
        
        gbc.gridy = 4;
        loginButton = new RoundedButton("Login");
        loginButton.setPreferredSize(new Dimension(200, 40));
        loginButton.addActionListener(e -> performLogin());
        loginCard.add(loginButton, gbc);
        
        gbc.gridy = 5;
        registerButton = new RoundedButton("Register New Trader");
        registerButton.setBackground(new Color(46, 204, 113));
        registerButton.setPreferredSize(new Dimension(200, 40));
        registerButton.addActionListener(e -> showRegisterFrame());
        loginCard.add(registerButton, gbc);
        
        gbc.gridy = 6;
        JLabel adminLabel = new JLabel("<html><center><u>Admin Login</u></center></html>");
        adminLabel.setForeground(themeColor);
        adminLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        adminLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                showAdminLogin();
            }
        });
        loginCard.add(adminLabel, gbc);
        
        centerPanel.add(loginCard);
        
        add(titlePanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
    }
    
    private void setupFrame() {
        setTitle("BarterZone - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 600);
        setLocationRelativeTo(null);
        setResizable(false);
    }
    
    private void performLogin() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        
        if (username.isEmpty() || password.isEmpty()) {
            errorLabel.setText("Please fill in all fields");
            return;
        }
        
        errorLabel.setText(" ");
        
        try {
            // Try trader login first
            Trader trader = authService.authenticateTrader(username, password);
            
            if (trader != null) {
                if ("approved".equalsIgnoreCase(trader.getStatus())) {
                    JOptionPane.showMessageDialog(this, 
                        "Login successful! Welcome, " + trader.getFullName(),
                        "Success", 
                        JOptionPane.INFORMATION_MESSAGE);
                    
                    // Open trader dashboard
                    openTraderDashboard(trader);
                } else {
                    errorLabel.setText("Your account is '" + trader.getStatus() + "'. Please wait for admin approval.");
                }
            } else {
                errorLabel.setText("Invalid username or password!");
            }
        } catch (SQLException ex) {
            errorLabel.setText("Database error: " + ex.getMessage());
        }
    }
    
    private void showAdminLogin() {
        JPanel adminPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        adminPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JTextField adminUserField = new JTextField();
        JPasswordField adminPassField = new JPasswordField();
        
        adminPanel.add(new JLabel("Admin Username:"));
        adminPanel.add(adminUserField);
        adminPanel.add(new JLabel("Admin Password:"));
        adminPanel.add(adminPassField);
        
        int result = JOptionPane.showConfirmDialog(this, adminPanel, 
            "Admin Login", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        
        if (result == JOptionPane.OK_OPTION) {
            String adminUser = adminUserField.getText();
            String adminPass = new String(adminPassField.getPassword());
            
            try {
                Admin admin = authService.authenticateAdmin(adminUser, adminPass);
                
                if (admin != null) {
                    JOptionPane.showMessageDialog(this, 
                        "Admin login successful!", 
                        "Success", 
                        JOptionPane.INFORMATION_MESSAGE);
                    
                    // Open admin dashboard
                    openAdminDashboard(admin);
                } else {
                    JOptionPane.showMessageDialog(this, 
                        "Invalid admin credentials.", 
                        "Error", 
                        JOptionPane.ERROR_MESSAGE);
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, 
                    "Database error: " + ex.getMessage(), 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void showRegisterFrame() {
        RegisterFrame registerFrame = new RegisterFrame();
        registerFrame.setVisible(true);
        this.dispose();
    }
    
    private void openTraderDashboard(Trader trader) {
        TraderFrame traderFrame = new TraderFrame(trader);
        traderFrame.setVisible(true);
        this.dispose();
    }
    
    private void openAdminDashboard(Admin admin) {
        AdminFrame adminFrame = new AdminFrame(admin);
        adminFrame.setVisible(true);
        this.dispose();
    }
}