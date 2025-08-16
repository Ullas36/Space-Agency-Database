import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DashboardFrame extends JFrame {
    private List<Scientist> scientists;
    private JTable scientistTable;
    private ScientistTableModel tableModel;

    public DashboardFrame() {
        setTitle("Dashboard");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        scientists = new ArrayList<>();
        tableModel = new ScientistTableModel(scientists);
        scientistTable = new JTable(tableModel);

        JButton addScientistButton = new JButton("Add Scientist");
        addScientistButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                AddScientistDialog dialog = new AddScientistDialog(DashboardFrame.this);
                dialog.setVisible(true);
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

        add(new JScrollPane(scientistTable), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        loadScientists();
    }

    private void loadScientists() {
        scientists.clear();
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM scientists")) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String field = rs.getString("field");
                String email = rs.getString("email");
                scientists.add(new Scientist(id, name, field, email));
            }
            tableModel.fireTableDataChanged();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void addScientist(Scientist scientist) {
        scientists.add(scientist);
        tableModel.fireTableDataChanged();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DashboardFrame().setVisible(true));
    }
}
