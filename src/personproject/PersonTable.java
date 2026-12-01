package personproject;

import java.util.ArrayList;
import javax.swing.*;
import java.awt.*;

public class PersonTable extends JFrame {

    public PersonTable(ArrayList<Person> list) {

        setTitle("Person Table");

        PersonTableModel tableModel = new PersonTableModel(list);
        JTable myTable = new JTable(tableModel);

        add(new JScrollPane(myTable), BorderLayout.CENTER);

        setSize(600, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }
}
