package src.src;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class MissionFrame extends JFrame {
    private List<Mission> missions;
    private JTable missionTable;
    private MissionTableModel tableModel;
    private JTextField searchField;
    private JButton searchButton;

    public MissionFrame() {
        setTitle("Missions");
        setSize(1920, 1080);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        missions = new ArrayList<>();
        tableModel = new MissionTableModel(missions);
        missionTable = new JTable(tableModel);

        // Create search panel
        JPanel searchPanel = new JPanel(new FlowLayout());
        searchField = new JTextField(20);
        searchButton = new JButton("Search");

        JLabel searchLabel = new JLabel("Search:");
        searchLabel.setForeground(new Color(220, 220, 220)); // Gainsboro
        searchField.setForeground(new Color(47, 79, 79));    // Dark Slate Gray

        searchField.setBackground(Color.LIGHT_GRAY); // Light Gray
        searchButton.setForeground(Color.WHITE); // White
        searchButton.setBackground(Color.DARK_GRAY); // Dark Gray

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);

        // Change background color and text color
        Color backgroundColor = new Color(105, 105, 105); // Dim Gray
        Color textColor = new Color(220, 220, 220); // Gainsboro
        Color headerColor = new Color(112, 128, 144); // Slate Gray
        Color headerTextColor = new Color(255, 255, 240); // Ivory
        Color rowColor = new Color(211, 211, 211); // Light Gray
        Color rowTextColor = new Color(47, 79, 79); // Dark Slate Gray

        getContentPane().setBackground(backgroundColor);
        searchPanel.setBackground(backgroundColor);
        missionTable.setBackground(rowColor);
        missionTable.setForeground(rowTextColor);
        JScrollPane scrollPane = new JScrollPane(missionTable);
        scrollPane.getViewport().setBackground(backgroundColor);

        // Customize table header
        JTableHeader tableHeader = missionTable.getTableHeader();
        tableHeader.setBackground(headerColor);
        tableHeader.setForeground(headerTextColor);

        // Customize table rows
        DefaultTableCellRenderer cellRenderer = new DefaultTableCellRenderer();
        cellRenderer.setBackground(rowColor);
        cellRenderer.setForeground(rowTextColor);
        for (int i = 0; i < missionTable.getColumnCount(); i++) {
            missionTable.getColumnModel().getColumn(i).setCellRenderer(cellRenderer);
        }

        add(searchPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Add action listener for search button
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadMissions(searchField.getText());
            }
        });

        loadMissions(null); // Load all missions initially
    }

    private void loadMissions(String searchQuery) {
        missions.clear();
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(buildQuery(searchQuery))) {

            // Populate missions list with results
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String objective = rs.getString("objective");
                int scientistId = rs.getInt("scientist_id");
                int spacecraftId = rs.getInt("spacecraft_id");
                int launchStationId = rs.getInt("launch_station_id");
                missions.add(new Mission(id, name, objective, scientistId, spacecraftId, launchStationId));
            }
            tableModel.fireTableDataChanged(); // Refresh table
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private String buildQuery(String searchQuery) {
        String baseQuery = "SELECT * FROM missions";
        if (searchQuery != null && !searchQuery.trim().isEmpty()) {
            baseQuery += " WHERE name LIKE '%" + searchQuery + "%'";
        }
        return baseQuery;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new MissionFrame().setVisible(true);
            }
        });
    }
}
