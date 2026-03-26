package schengenapp.v3.ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import schengenapp.v3.model.Person;
import schengenapp.v3.service.DataService;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

public class MainFrame extends JFrame {

    private final List<Person> people;
    private final DataService dataService = new DataService();

    private JTable table;
    private DaysTableModel tableModel;

    private final int INITIAL_DAYS = 90;

    public MainFrame() {

        setTitle("Bošnjački transport - Šengen zona");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        people = dataService.loadPeople();

        initUI();
    }

    private void initUI() {

        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField nameInput = new JTextField(20);
        JButton addButton = new JButton("Dodaj ime");
        JButton deleteButton = new JButton("Obriši osobu");

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));

        topPanel.add(new JLabel("Dodaj novo ime:"));
        topPanel.add(nameInput);
        topPanel.add(addButton);
        topPanel.add(deleteButton);

        main.add(topPanel, BorderLayout.NORTH);

        tableModel = new DaysTableModel(people);
        table = new JTable(tableModel);
        table.setFillsViewportHeight(true);

        JScrollPane scrollPane = new JScrollPane(table);

        JPanel centerPanel = new JPanel(new BorderLayout());

        centerPanel.add(scrollPane, BorderLayout.CENTER);

        main.add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());

        JLabel infoLeft = new JLabel("Klikom na broj preostalih dana otvara se kalendar.");
        JLabel infoRight = new JLabel("Programmed by Dušan Savić");

        bottomPanel.add(infoLeft, BorderLayout.WEST);
        bottomPanel.add(infoRight, BorderLayout.EAST);

        main.add(bottomPanel, BorderLayout.SOUTH);

        add(main);

        addButton.addActionListener(e -> {

            String name = nameInput.getText().trim();

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Unesite ime.", "Greška", JOptionPane.ERROR_MESSAGE);
                return;
            }

            people.add(new Person(name, INITIAL_DAYS));

            tableModel.fireTableDataChanged();

            dataService.savePeople(people);

            nameInput.setText("");
        });

        deleteButton.addActionListener(e -> {

            int row = table.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(this,
                        "Izaberite osobu koju želite obrisati.",
                        "Greška",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            people.remove(row);

            tableModel.fireTableDataChanged();

            dataService.savePeople(people);
        });

        table.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                int row = table.rowAtPoint(e.getPoint());
                int col = table.columnAtPoint(e.getPoint());

                if (col == 1) {

                    Person p = people.get(row);

                    DatePickerDialog dialog  = new DatePickerDialog(MainFrame.this, p);

                    dialog.setVisible(true);

                    tableModel.fireTableDataChanged();

                    dataService.savePeople(people);
                }
            }
        });
    }
    
}