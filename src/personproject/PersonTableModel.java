package personproject;

import java.util.ArrayList;
import javax.swing.table.AbstractTableModel;

public class PersonTableModel extends AbstractTableModel {

    private String[] columnNames = {"Name", "Date of Birth", "Type"};
    private ArrayList<Person> list;

    public PersonTableModel(ArrayList<Person> list) {
        this.list = list;
    }

    @Override
    public int getRowCount() {
        return list.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    @Override
    public Object getValueAt(int row, int column) {
        Person person = list.get(row);

        switch (column) {
            case 0:
                return person.getName();
            case 1:
                return person.getDOB().getDate();
            case 2:
                if (person instanceof Teacher) {
                    return "Teacher";
                } else {
                    return "Student";
                }
            default:
                return null;
        }
    }
}
