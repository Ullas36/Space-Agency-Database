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

public class SpacecraftFrame extends JFrame {
    private List<Spacecraft> spacecrafts;
    private JTable spacecraftTable;
    private SpacecraftTableModel tableModel;
    private JTextField searchField;
    private JButton searchButton;

    public SpacecraftFrame() {
        setTitle("Spacecrafts");
        setSize(1920, 1080);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        spacecrafts = new ArrayList<>();
        tableModel = new SpacecraftTableModel(spacecrafts);
        spacecraftTable = new JTable(tableModel);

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
        spacecraftTable.setBackground(rowColor);
        spacecraftTable.setForeground(rowTextColor);
        JScrollPane scrollPane = new JScrollPane(spacecraftTable);
        scrollPane.getViewport().setBackground(backgroundColor);

        // Customize table header
        JTableHeader tableHeader = spacecraftTable.getTableHeader();
        tableHeader.setBackground(headerColor);
        tableHeader.setForeground(headerTextColor);

        // Customize table rows
        DefaultTableCellRenderer cellRenderer = new DefaultTableCellRenderer();
        cellRenderer.setBackground(rowColor);
        cellRenderer.setForeground(rowTextColor);
        for (int i = 0; i < spacecraftTable.getColumnCount(); i++) {
            spacecraftTable.getColumnModel().getColumn(i).setCellRenderer(cellRenderer);
        }

        add(searchPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Add action listener for search button
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadSpacecrafts(searchField.getText());
            }
        });

        loadSpacecrafts(null); // Load all spacecrafts initially
    }

    private void loadSpacecrafts(String searchQuery) {
        spacecrafts.clear();
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(buildQuery(searchQuery))) {

            // Populate spacecrafts list with results
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String type = rs.getString("type");
                spacecrafts.add(new Spacecraft(id, name, type));
            }
            tableModel.fireTableDataChanged(); // Refresh table
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private String buildQuery(String searchQuery) {
        String baseQuery = "SELECT * FROM spacecrafts";
        if (searchQuery != null && !searchQuery.trim().isEmpty()) {
            baseQuery += " WHERE name LIKE '%" + searchQuery + "%'";
        }
        return baseQuery;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new SpacecraftFrame().setVisible(true);
            }
        });
    }
}
