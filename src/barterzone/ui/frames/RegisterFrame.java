package barterzone.ui.frames;

import barterzone.services.AuthService;
import barterzone.ui.components.PlaceholderTextField;
import barterzone.ui.components.RoundedButton;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class RegisterFrame extends JFrame {
    private PlaceholderTextField usernameField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;
    private PlaceholderTextField fullNameField;
    private PlaceholderTextField emailField;
    private PlaceholderTextField contactField;
    private PlaceholderTextField locationField;
    private RoundedButton registerButton;
    private RoundedButton backButton;
    private JLabel errorLabel;
    private Color themeColor = new Color(37, 150, 190);
    private AuthService authService;
    
    public RegisterFrame() {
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
        JLabel titleLabel = new JLabel("Register New Trader");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(themeColor);
        titlePanel.add(titleLabel);
        
        // Center panel with registration form
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(new Color(240, 245, 249));
        
        // Registration card with scroll
        JPanel registerCard = new JPanel();
        registerCard.setLayout(new GridBagLayout());
        registerCard.setBackground(Color.WHITE);
        registerCard.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridwidth = 2;
        
        int row = 0;
        
        gbc.gridy = row++;
        JLabel formTitle = new JLabel("Trader Registration Form", SwingConstants.CENTER);
        formTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        formTitle.setForeground(themeColor);
        registerCard.add(formTitle, gbc);
        
        gbc.gridy = row++;
        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        registerCard.add(userLabel, gbc);
        
        gbc.gridy = row++;
        usernameField = new PlaceholderTextField("Enter username");
        usernameField.setPreferredSize(new Dimension(250, 35));
        registerCard.add(usernameField, gbc);
        
        gbc.gridy = row++;
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        registerCard.add(passLabel, gbc);
        
        gbc.gridy = row++;
        passwordField = new JPasswordField();
        passwordField.setPreferredSize(new Dimension(250, 35));
        registerCard.add(passwordField, gbc);
        
        gbc.gridy = row++;
        JLabel confirmLabel = new JLabel("Confirm Password:");
        confirmLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        registerCard.add(confirmLabel, gbc);
        
        gbc.gridy = row++;
        confirmPasswordField = new JPasswordField();
        confirmPasswordField.setPreferredSize(new Dimension(250, 35));
        registerCard.add(confirmPasswordField, gbc);
        
        gbc.gridy = row++;
        JLabel nameLabel = new JLabel("Full Name:");
        nameLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        registerCard.add(nameLabel, gbc);
        
        gbc.gridy = row++;
        fullNameField = new PlaceholderTextField("Enter full name");
        fullNameField.setPreferredSize(new Dimension(250, 35));
        registerCard.add(fullNameField, gbc);
        
        gbc.gridy = row++;
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        registerCard.add(emailLabel, gbc);
        
        gbc.gridy = row++;
        emailField = new PlaceholderTextField("Enter email");
        emailField.setPreferredSize(new Dimension(250, 35));
        registerCard.add(emailField, gbc);
        
        gbc.gridy = row++;
        JLabel contactLabel = new JLabel("Contact:");
        contactLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        registerCard.add(contactLabel, gbc);
        
        gbc.gridy = row++;
        contactField = new PlaceholderTextField("Enter contact number");
        contactField.setPreferredSize(new Dimension(250, 35));
        registerCard.add(contactField, gbc);
        
        gbc.gridy = row++;
        JLabel locationLabel = new JLabel("Location:");
        locationLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        registerCard.add(locationLabel, gbc);
        
        gbc.gridy = row++;
        locationField = new PlaceholderTextField("Enter location");
        locationField.setPreferredSize(new Dimension(250, 35));
        registerCard.add(locationField, gbc);
        
        gbc.gridy = row++;
        errorLabel = new JLabel(" ", SwingConstants.CENTER);
        errorLabel.setForeground(Color.RED);
        errorLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        registerCard.add(errorLabel, gbc);
        
        gbc.gridy = row;
        gbc.gridwidth = 1;
        backButton = new RoundedButton("Back to Login");
        backButton.setBackground(new Color(108, 117, 125));
        backButton.setPreferredSize(new Dimension(150, 40));
        backButton.addActionListener(e -> goBackToLogin());
        registerCard.add(backButton, gbc);
        
        gbc.gridx = 1;
        registerButton = new RoundedButton("Register");
        registerButton.setPreferredSize(new Dimension(150, 40));
        registerButton.addActionListener(e -> performRegistration());
        registerCard.add(registerButton, gbc);
        
        JScrollPane scrollPane = new JScrollPane(registerCard);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(Color.WHITE);
        
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        
        add(titlePanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
    }
    
    private void setupFrame() {
        setTitle("BarterZone - Registration");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 700);
        setLocationRelativeTo(null);
        setResizable(false);
    }
    
    private void performRegistration() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());
        String fullName = fullNameField.getText();
        String email = emailField.getText();
        String contact = contactField.getText();
        String location = locationField.getText();
        
        // Validation
        if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty() || 
            fullName.isEmpty() || email.isEmpty() || contact.isEmpty() || location.isEmpty()) {
            errorLabel.setText("Please fill in all fields");
            return;
        }
        
        if (!password.equals(confirmPassword)) {
            errorLabel.setText("Passwords do not match");
            return;
        }
        
        if (password.length() < 6) {
            errorLabel.setText("Password must be at least 6 characters");
            return;
        }
        
        try {
            if (authService.isUsernameTaken(username)) {
                errorLabel.setText("Username is already taken");
                return;
            }
            
            boolean success = authService.registerTrader(username, password, fullName, email, contact, location);
            
            if (success) {
                JOptionPane.showMessageDialog(this,
                    "Registration successful!\n\nYour account is now pending admin approval.\n" +
                    "You will be able to login once approved.",
                    "Registration Complete",
                    JOptionPane.INFORMATION_MESSAGE);
                
                goBackToLogin();
            } else {
                errorLabel.setText("Registration failed. Please try again.");
            }
        } catch (SQLException ex) {
            errorLabel.setText("Database error: " + ex.getMessage());
        }
    }
    
    private void goBackToLogin() {
        LoginFrame loginFrame = new LoginFrame();
        loginFrame.setVisible(true);
        this.dispose();
    }
}