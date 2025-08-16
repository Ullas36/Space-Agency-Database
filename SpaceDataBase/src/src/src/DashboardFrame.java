package src.src;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.util.ArrayList;
import java.util.List;

public class DashboardFrame extends JFrame {
    private List<Scientist> scientists;

    public DashboardFrame() {
        setTitle("Dashboard");
        setSize(1920, 1080);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        scientists = new ArrayList<>();

        // Load and resize the background image
        JLabel background = new JLabel();
        try {
            BufferedImage originalImage = ImageIO.read(new File("C:/Users/Ullas/IdeaProjects/space4.jpg"));
            Image scaledImage = originalImage.getScaledInstance(1920, 1080, Image.SCALE_SMOOTH);
            background.setIcon(new ImageIcon(scaledImage));
        } catch (IOException e) {
            e.printStackTrace();
        }
        background.setLayout(null); // Use null layout for the background JLabel

        // Create a panel with a transparent background to hold the buttons
        JPanel buttonPanel = new JPanel(null);
        buttonPanel.setOpaque(false); // Make the panel transparent
        buttonPanel.setBounds(0, 0, 1920, 1080); // Set bounds for the button panel

        // Customize the buttons
        JButton addScientistButton = createStyledButton("Add Scientist");
        addScientistButton.setBounds(150, 130, 300, 50); // Set position and size
        addScientistButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                AddScientistDialog dialog = new AddScientistDialog(DashboardFrame.this);
                dialog.setVisible(true);
            }
        });

        JButton viewScientistButton = createStyledButton("View Scientist");
        viewScientistButton.setBounds(150, 220, 300, 50); // Set position and size
        viewScientistButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new ScientistFrame().setVisible(true);
            }
        });

        JButton launchStationButton = createStyledButton("View Launch Stations");
        launchStationButton.setBounds(150, 310, 300, 50); // Set position and size
        launchStationButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new LaunchStationFrame().setVisible(true);
            }
        });

        JButton spacecraftButton = createStyledButton("View Spacecrafts");
        spacecraftButton.setBounds(150, 400, 300, 50); // Set position and size
        spacecraftButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new SpacecraftFrame().setVisible(true);
            }
        });

        JButton missionButton = createStyledButton("View Missions");
        missionButton.setBounds(150, 490, 300, 50); // Set position and size
        missionButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new MissionFrame().setVisible(true);
            }
        });

        JButton spaceAgencyButton = createStyledButton("View Space Agencies");
        spaceAgencyButton.setBounds(150, 580, 300, 50); // Set position and size
        spaceAgencyButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new SpaceAgencyFrame().setVisible(true);
            }
        });

        // Add buttons to the panel
        buttonPanel.add(addScientistButton);
        buttonPanel.add(viewScientistButton);
        buttonPanel.add(launchStationButton);
        buttonPanel.add(spacecraftButton);
        buttonPanel.add(missionButton);
        buttonPanel.add(spaceAgencyButton);

        // Add the panel to the background
        background.add(buttonPanel);

        // Add the background to the frame
        add(background);
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setBackground(new Color(45, 45, 48)); // Set button background color
        button.setForeground(Color.WHITE); // Set button text color
        button.setFont(new Font("Arial", Font.BOLD, 23));
        button.setBorder(BorderFactory.createEmptyBorder()); // Remove default border
        button.setFocusPainted(false); // Remove focus border
        button.setContentAreaFilled(false); // Remove content area
        button.setOpaque(false); // Make the button opaque to apply background color

        // Rounded corners and shadow effect
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(255, 255, 255), 5, true), // Outer border with rounded corners
                BorderFactory.createEmptyBorder(10, 20, 10, 30) // Inner padding
        ));

        // Add hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(106, 105, 105));
                button.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(106, 105, 105), 5, true),
                        BorderFactory.createEmptyBorder(10, 20, 10, 20)
                ));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(255, 255, 255));
                button.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(255, 255, 255), 5, true),
                        BorderFactory.createEmptyBorder(10, 20, 10, 20)
                ));
            }
        });

        button.setPreferredSize(new Dimension(300, 50));
        return button;
    }

    public void addScientist(Scientist scientist) {
        scientists.add(scientist);
        // Notify the table model that the data has changed
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DashboardFrame().setVisible(true));
    }
}
