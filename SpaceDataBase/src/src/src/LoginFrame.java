package src.src;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class LoginFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;

    public LoginFrame() {
        setTitle("Login Page");
        setSize(1980, 1080);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Load and resize the background image
        JLabel background = new JLabel();
        try {
            BufferedImage originalImage = ImageIO.read(new File("C:/Users/Ullas/IdeaProjects/space1.jpg"));
            Image scaledImage = originalImage.getScaledInstance(1980, 1080, Image.SCALE_SMOOTH); // Adjust the size as needed
            background.setIcon(new ImageIcon(scaledImage));
        } catch (IOException e) {
            e.printStackTrace();
        }
        background.setLayout(new GridBagLayout()); // Use GridBagLayout for the background JLabel

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        // Create a custom panel with a translucent, rounded rectangle background
        JPanel translucentPanel = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.5f)); // Set translucency
                g2d.setColor(new Color(60, 63, 65)); // Set color
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20); // Draw rounded rectangle
                g2d.dispose();
            }
        };
        translucentPanel.setOpaque(false); // Make the panel transparent

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setForeground(Color.WHITE); // Set text color
        usernameLabel.setFont(new Font("Arial", Font.BOLD, 21));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.EAST;
        translucentPanel.add(usernameLabel, gbc);

        usernameField = new JTextField(20);
        usernameField.setBackground(new Color(66, 69, 71)); // Set field background color
        usernameField.setForeground(Color.WHITE); // Set text color
        usernameField.setCaretColor(Color.WHITE); // Set cursor color
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        translucentPanel.add(usernameField, gbc);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setForeground(Color.WHITE); // Set text color
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 21));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.EAST;
        translucentPanel.add(passwordLabel, gbc);

        passwordField = new JPasswordField(20);
        passwordField.setBackground(new Color(66, 69, 71)); // Set field background color
        passwordField.setForeground(Color.WHITE); // Set text color
        passwordField.setCaretColor(Color.WHITE); // Set cursor color
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.WEST;
        translucentPanel.add(passwordField, gbc);

        loginButton = new JButton("Login");
        loginButton.setBackground(new Color(111, 169, 181)); // Set button background color
        loginButton.setForeground(Color.WHITE); // Set button text color
        loginButton.setFont(new Font("sans serif", Font.BOLD, 20));
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        translucentPanel.add(loginButton, gbc);

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());

                if ("admin".equals(username) && "password".equals(password)) {
                    JOptionPane.showMessageDialog(null, "Login successful!");
                    new DashboardFrame().setVisible(true);
                    dispose(); // Close the login frame
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid username or password.");
                }
            }
        });




        // Position the translucent panel in the center of the page
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        background.add(translucentPanel, gbc);

        // Add the background to the frame
        add(background);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
