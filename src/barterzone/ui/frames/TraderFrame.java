package barterzone.ui.frames;

import barterzone.models.Trader;
import barterzone.ui.components.RoundedButton;
import javax.swing.*;
import java.awt.*;

public class TraderFrame extends JFrame {
    private Trader trader;
    private Color themeColor = new Color(37, 150, 190);
    
    public TraderFrame(Trader trader) {
        this.trader = trader;
        initComponents();
        setupFrame();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout());
        
        // Header panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(themeColor);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        JLabel welcomeLabel = new JLabel("Welcome, " + trader.getFullName());
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        welcomeLabel.setForeground(Color.WHITE);
        headerPanel.add(welcomeLabel, BorderLayout.WEST);
        
        RoundedButton logoutButton = new RoundedButton("Logout");
        logoutButton.setBackground(new Color(231, 76, 60));
        logoutButton.addActionListener(e -> logout());
        headerPanel.add(logoutButton, BorderLayout.EAST);
        
        // Sidebar
        JPanel sidebarPanel = new JPanel();
        sidebarPanel.setLayout(new BoxLayout(sidebarPanel, BoxLayout.Y_AXIS));
        sidebarPanel.setBackground(new Color(30, 40, 50));
        sidebarPanel.setPreferredSize(new Dimension(200, 0));
        
        String[] menuItems = {"Dashboard", "My Items", "Browse Items", "Trade Requests", 
                              "Trade History", "Messages", "Reports", "Profile"};
        
        for (String item : menuItems) {
            RoundedButton menuButton = new RoundedButton(item);
            menuButton.setHorizontalAlignment(SwingConstants.LEFT);
            menuButton.setBackground(new Color(30, 40, 50));
            menuButton.setForeground(Color.WHITE);
            menuButton.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
            sidebarPanel.add(menuButton);
        }
        
        // Content panel
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(Color.WHITE);
        
        JLabel contentLabel = new JLabel("Trader Dashboard - Coming Soon", SwingConstants.CENTER);
        contentLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        contentLabel.setForeground(Color.GRAY);
        contentPanel.add(contentLabel, BorderLayout.CENTER);
        
        add(headerPanel, BorderLayout.NORTH);
        add(sidebarPanel, BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);
    }
    
    private void setupFrame() {
        setTitle("BarterZone - Trader Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
    }
    
    private void logout() {
        LoginFrame loginFrame = new LoginFrame();
        loginFrame.setVisible(true);
        this.dispose();
    }
}   