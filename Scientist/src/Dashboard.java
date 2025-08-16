import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Dashboard extends JFrame {
    private JTable table;
    private DefaultTableModel tableModel;

    public Dashboard() {
        setTitle("Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);

        // Create the table model and table
        tableModel = new DefaultTableModel(new String[]{"Name", "Field", "Email"}, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), "Center");

        // Add data to the table
        loadData();

        // Create and add the "Add Scientist" button
        JButton addScientistButton = new JButton("Add Scientist");
        add(addScientistButton, "South");
    }

    private void loadData() {
        Connection connection = DatabaseConnection.getConnection();
        if (connection != null) {
            try {
                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery("SELECT * FROM scientists");

                while (resultSet.next()) {
                    String name = resultSet.getString("name");
                    String field = resultSet.getString("field");
                    String email = resultSet.getString("email");

                    tableModel.addRow(new Object[]{name, field, email});
                }

                resultSet.close();
                statement.close();
                connection.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Dashboard dashboard = new Dashboard();
            dashboard.setVisible(true);
        });
    }
}
