package schengenapp.v3;

import javax.swing.SwingUtilities;
import schengenapp.v3.ui.MainFrame;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            MainFrame frame = new MainFrame();
            frame.setVisible(true);

        });
    }
}