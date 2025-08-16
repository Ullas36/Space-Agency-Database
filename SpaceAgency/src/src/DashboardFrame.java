package src;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class DashboardFrame extends JFrame {
    private List<Scientist> scientists;

    public DashboardFrame() {
        setTitle("Dashboard");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        scientists = new ArrayList<>();

        JButton addScientistButton = new JButton("Add Scientist");
        addScientistButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                AddScientistDialog dialog = new AddScientistDialog(DashboardFrame.this);
                dialog.setVisible(true);
            }
        });

        JButton ScientistButton = new JButton("View Scientist");
        ScientistButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new ScientistFrame().setVisible(true);
            }
        });

        JButton launchStationButton = new JButton("View Launch Stations");
        launchStationButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new LaunchStationFrame().setVisible(true);
            }
        });

        JButton spacecraftButton = new JButton("View Spacecrafts");
        spacecraftButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new SpacecraftFrame().setVisible(true);
            }
        });

        JButton missionButton = new JButton("View Missions");
        missionButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new MissionFrame().setVisible(true);
            }
        });

        JButton spaceAgencyButton = new JButton("View Space Agencies");
        spaceAgencyButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new SpaceAgencyFrame().setVisible(true);
            }
        });

        setLayout(new BorderLayout());
        JPanel buttonPanel = new JPanel(new GridLayout(5, 1));
        buttonPanel.add(addScientistButton);
        buttonPanel.add(launchStationButton);
        buttonPanel.add(spacecraftButton);
        buttonPanel.add(missionButton);
        buttonPanel.add(spaceAgencyButton);
        buttonPanel.add(ScientistButton);

        add(buttonPanel, BorderLayout.NORTH);
    }

    public void addScientist(Scientist scientist) {
        scientists.add(scientist);
        // Notify the table model that the data has changed
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DashboardFrame().setVisible(true));
    }
}
