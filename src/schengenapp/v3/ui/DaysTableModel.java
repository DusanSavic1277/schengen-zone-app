package schengenapp.v3.ui;

import schengenapp.v3.model.Person;
import javax.swing.table.AbstractTableModel;
import java.util.List;

public class DaysTableModel extends AbstractTableModel {

    private final List<Person> people;

    private final String[] columns = {
            "Ime osobe",
            "Preostali dani"
    };

    public DaysTableModel(List<Person> people) {
        this.people = people;
    }

    @Override
    public int getRowCount() {
        return people.size();
    }

    @Override
    public int getColumnCount() {
        return columns.length;
    }

    @Override
    public String getColumnName(int column) {
        return columns[column];
    }

    @Override
    public Object getValueAt(int row, int col) {

        Person p = people.get(row);

        if (col == 0) return p.getName();
        return p.getDaysLeft();
    }
}