package java_project;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class LoginSignup extends JFrame {
    JTextField idField;
    JPasswordField passField;
    JButton loginBtn, signupBtn;
    Connection conn;

    public LoginSignup() {
        setTitle("⚽ Login / Signup");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the frame

        // Panel with Mehroon background
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(128, 0, 0)); // Mehroon

        // Image panel
        JLabel imageLabel = new JLabel();
        ImageIcon icon = new ImageIcon("football.png"); // Image must be in project folder
        Image img = icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        imageLabel.setIcon(new ImageIcon(img));
        imageLabel.setHorizontalAlignment(JLabel.CENTER);
        panel.add(imageLabel, BorderLayout.NORTH);

        // Center form panel
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        formPanel.setBackground(new Color(128, 0, 0));

        JLabel userLabel = new JLabel("User ID:");
        userLabel.setForeground(Color.WHITE);
        idField = new JTextField();

        JLabel passLabel = new JLabel("Password:");
        passLabel.setForeground(Color.WHITE);
        passField = new JPasswordField();

        loginBtn = new JButton("Login");
        signupBtn = new JButton("Signup");

        formPanel.add(userLabel);
        formPanel.add(idField);
        formPanel.add(passLabel);
        formPanel.add(passField);
        formPanel.add(loginBtn);
        formPanel.add(signupBtn);

        panel.add(formPanel, BorderLayout.CENTER);
        add(panel);

        connectDB();

        loginBtn.addActionListener(e -> login());
        signupBtn.addActionListener(e -> signup());

        setVisible(true);
    }

    void connectDB() {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            conn = DriverManager.getConnection(
                "jdbc:oracle:thin:@10.11.0.21:1521:XE", "FA24CS008", "oracle");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "DB Connection Error: " + e.getMessage());
        }
    }

    void login() {
        try {
            PreparedStatement ps = conn.prepareStatement(
                "SELECT * FROM Users WHERE user_id = ? AND password = ?");
            ps.setString(1, idField.getText());
            ps.setString(2, new String(passField.getPassword()));
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Login successful!");
                dispose(); // Close login window
                openDashboard(); // Open styled dashboard
            } else {
                JOptionPane.showMessageDialog(this, "Invalid ID or Password");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Login error: " + e.getMessage());
        }
    }

    void signup() {
        try {
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO Users(user_id, password) VALUES (?, ?)");
            ps.setString(1, idField.getText());
            ps.setString(2, new String(passField.getPassword()));
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Signup successful!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Signup error: " + e.getMessage());
        }
    }

    void openDashboard() {
        new Dashboard(); // Use the styled Dashboard
    }

    public static void main(String[] args) {
        new LoginSignup();
    }
}
