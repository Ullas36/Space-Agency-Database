package src.src;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AddScientistDialog extends JDialog {
    private JTextField nameField;
    private JTextField fieldField;
    private JTextField emailField;
    private JButton addButton;
    private DashboardFrame dashboard;

    public AddScientistDialog(DashboardFrame dashboard) {
        this.dashboard = dashboard;
        setTitle("Add Scientist");
        setSize(300, 200);
        setLocationRelativeTo(dashboard);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 2));

        panel.add(new JLabel("Name:"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Field:"));
        fieldField = new JTextField();
        panel.add(fieldField);

        panel.add(new JLabel("Email:"));
        emailField = new JTextField();
        panel.add(emailField);

        addButton = new JButton("Add");
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText();
                String field = fieldField.getText();
                String email = emailField.getText();

                try (Connection conn = DatabaseConnection.getConnection();
                     PreparedStatement pstmt = conn.prepareStatement("INSERT INTO scientists (name, field, email) VALUES (?, ?, ?)")) {

                    pstmt.setString(1, name);
                    pstmt.setString(2, field);
                    pstmt.setString(3, email);
                    pstmt.executeUpdate();

                    dashboard.addScientist(new Scientist(0, name, field, email));
                    dispose();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        });
        panel.add(addButton);

        add(panel);
    }
}
