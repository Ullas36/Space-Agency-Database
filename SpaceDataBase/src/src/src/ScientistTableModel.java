package src.src;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class ScientistTableModel extends AbstractTableModel {
    private final List<Scientist> scientists;
    private final String[] columnNames = {"ID", "Name", "Field", "Email"};

    public ScientistTableModel(List<Scientist> scientists) {
        this.scientists = scientists;
    }

    @Override
    public int getRowCount() {
        return scientists.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Scientist scientist = scientists.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return scientist.getId();
            case 1:
                return scientist.getName();
            case 2:
                return scientist.getField();
            case 3:
                return scientist.getEmail();
            default:
                return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }
}
