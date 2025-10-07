package java_project;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class PlayerForm extends JFrame {
    Connection conn;
    JTextField idField, nameField, ageField, positionField, jerseyField, teamIdField;

    public PlayerForm() {
        setTitle("Add New Player");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // 🎨 Create a panel with mehroon background
        JPanel panel = new JPanel(new GridLayout(8, 2, 10, 10));
        panel.setBackground(new Color(128, 0, 0)); // Mehroon

        JLabel[] labels = {
            new JLabel("Player ID:"),
            new JLabel("Name:"),
            new JLabel("Age:"),
            new JLabel("Position:"),
            new JLabel("Jersey Number:"),
            new JLabel("Team ID:")
        };

        for (JLabel label : labels) {
            label.setForeground(Color.WHITE);
            label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        }

        idField = new JTextField();
        nameField = new JTextField();
        ageField = new JTextField();
        positionField = new JTextField();
        jerseyField = new JTextField();
        teamIdField = new JTextField();

        panel.add(labels[0]); panel.add(idField);
        panel.add(labels[1]); panel.add(nameField);
        panel.add(labels[2]); panel.add(ageField);
        panel.add(labels[3]); panel.add(positionField);
        panel.add(labels[4]); panel.add(jerseyField);
        panel.add(labels[5]); panel.add(teamIdField);

        JButton insertButton = new JButton("Insert Player");
        insertButton.setBackground(Color.WHITE);
        insertButton.setForeground(new Color(128, 0, 0));
        insertButton.setFont(new Font("Segoe UI", Font.BOLD, 14));

        panel.add(new JLabel()); // Empty cell
        panel.add(insertButton);

        add(panel);
        setVisible(true);

        // DB Connection
        try {
            conn = DriverManager.getConnection(
                "jdbc:oracle:thin:@10.11.0.21:1521:XE", 
                "FA24CS008", 
                "oracle"
            );
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "DB Connection Error: " + e.getMessage());
        }

        // Button Action
        insertButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                insertPlayer();
            }
        });
    }

    void insertPlayer() {
        try {
            int age = Integer.parseInt(ageField.getText());
            int jersey = Integer.parseInt(jerseyField.getText());

            if (idField.getText().isEmpty() || nameField.getText().isEmpty() ||
                positionField.getText().isEmpty() || teamIdField.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields must be filled.");
                return;
            }

            // Check if team ID exists
            PreparedStatement checkTeam = conn.prepareStatement("SELECT team_id FROM Team WHERE team_id = ?");
            checkTeam.setString(1, teamIdField.getText());
            ResultSet rs = checkTeam.executeQuery();
            if (!rs.next()) {
                JOptionPane.showMessageDialog(this, "Team ID does not exist in Team table.");
                return;
            }

            PreparedStatement ps = conn.prepareStatement("INSERT INTO Player VALUES (?, ?, ?, ?, ?, ?)");
            ps.setString(1, idField.getText());
            ps.setString(2, nameField.getText());
            ps.setInt(3, age);
            ps.setString(4, positionField.getText());
            ps.setInt(5, jersey);
            ps.setString(6, teamIdField.getText());

            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Player Inserted!");

            // Open next form
            dispose();
            new VenueForm();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Age and Jersey must be numbers.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Insert Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new PlayerForm();
    }
}
