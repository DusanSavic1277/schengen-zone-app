package schengenapp.v3.ui;

import schengenapp.v3.model.Person;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.*;

public class DatePickerDialog extends JDialog {

    private final int INITIAL_DAYS = 90;
    private final int MAX_LOOKBACK = 180;

    public DatePickerDialog(Frame parent, Person person) {

        super(parent, "Odaberite dane za " + person.getName(), true);

        setSize(420,520);
        setLocationRelativeTo(parent);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));

        LocalDate today = LocalDate.now();
        LocalDate startWindow = today.minusDays(MAX_LOOKBACK);
        
        person.getReservedDates().removeIf(d -> d.isBefore(startWindow));
        person.setDaysLeft(
                Math.max(0, INITIAL_DAYS - person.getReservedDates().size())
        );

        JLabel label = new JLabel("Preostali dostupni dani: " + person.getDaysLeft());
        panel.add(label);

        JPanel checkPanel = new JPanel();
        checkPanel.setLayout(new BoxLayout(checkPanel,BoxLayout.Y_AXIS));

        JScrollPane scroll = new JScrollPane(checkPanel);
        scroll.setPreferredSize(new Dimension(360,320));

        Map<LocalDate,JCheckBox> checkMap = new LinkedHashMap<>();

        for(LocalDate d = startWindow; !d.isAfter(today); d = d.plusDays(1)){

            boolean selected = person.getReservedDates().contains(d);

            JCheckBox cb = new JCheckBox(d.toString(),selected);

            checkMap.put(d,cb);

            checkPanel.add(cb);
        }

        panel.add(scroll);

        JPanel buttons = new JPanel();

        JButton apply = new JButton("Primeni");
        JButton cancel = new JButton("Otkaži");

        buttons.add(cancel);
        buttons.add(apply);

        panel.add(buttons);

        add(panel);

        apply.addActionListener(e -> {

            Set<LocalDate> newReserved = new HashSet<>();

            for(Map.Entry<LocalDate,JCheckBox> entry : checkMap.entrySet()){

                if(entry.getValue().isSelected()){
                    newReserved.add(entry.getKey());
                }
            }

            if(newReserved.size() > INITIAL_DAYS){

                JOptionPane.showMessageDialog(this,
                        "Ne možete izabrati više od 90 dana");

                return;
            }

            person.setReservedDates(newReserved);

            person.setDaysLeft(
                    Math.max(0, INITIAL_DAYS - newReserved.size())
            );

            dispose();
        });

        cancel.addActionListener(e -> dispose());
    }
    
}