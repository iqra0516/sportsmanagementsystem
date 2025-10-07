package java_project;

import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class VenueForm extends JFrame {
    JTextField idField, nameField, capField, countryField, cityField, coordField;
    JButton insertBtn;
    Connection conn;

    public VenueForm() {
        setTitle("Add New Venue");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // 🌈 Panel with GridLayout and Mehroon Background
        JPanel panel = new JPanel(new GridLayout(7, 2, 10, 10));
        panel.setBackground(new Color(128, 0, 0));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Labels with white text
        JLabel[] labels = {
            new JLabel("Venue ID:"),
            new JLabel("Name:"),
            new JLabel("Capacity:"),
            new JLabel("Country:"),
            new JLabel("City:"),
            new JLabel("Map Coordinates:")
        };
        for (JLabel label : labels) {
            label.setForeground(Color.WHITE);
            label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        }

        // Fields
        idField = new JTextField();
        nameField = new JTextField();
        capField = new JTextField();
        countryField = new JTextField();
        cityField = new JTextField();
        coordField = new JTextField();

        // Button
        insertBtn = new JButton("Insert Venue");
        insertBtn.setBackground(Color.WHITE);
        insertBtn.setForeground(new Color(128, 0, 0));
        insertBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));

        // Add components to panel
        panel.add(labels[0]); panel.add(idField);
        panel.add(labels[1]); panel.add(nameField);
        panel.add(labels[2]); panel.add(capField);
        panel.add(labels[3]); panel.add(countryField);
        panel.add(labels[4]); panel.add(cityField);
        panel.add(labels[5]); panel.add(coordField);
        panel.add(new JLabel()); panel.add(insertBtn); // empty cell + button

        add(panel);

        connectDB();
        insertBtn.addActionListener(e -> insertVenue());

        setVisible(true);
    }

    void connectDB() {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            conn = DriverManager.getConnection(
                "jdbc:oracle:thin:@10.11.0.21:1521:XE",
                "FA24CS008",
                "oracle"
            );
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "DB Connection Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    void insertVenue() {
        try {
            PreparedStatement ps = conn.prepareStatement("INSERT INTO Venue VALUES (?, ?, ?, ?, ?, ?)");
            ps.setString(1, idField.getText());
            ps.setString(2, nameField.getText());
            ps.setInt(3, Integer.parseInt(capField.getText()));
            ps.setString(4, countryField.getText());
            ps.setString(5, cityField.getText());
            ps.setString(6, coordField.getText());
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Venue Inserted!");
            dispose();  // Close this form

            new MatchForm(); // Open next form

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Insert Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Capacity must be a number.");
        }
    }

    public static void main(String[] args) {
        new VenueForm();
    }
}
