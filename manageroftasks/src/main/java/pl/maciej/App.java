package pl.maciej;

import javax.swing.SwingUtilities;

public class App{
    public static void main( String[] args )
    {
        SwingUtilities.invokeLater(() -> {
            MainUI ui = new MainUI();
            ui.showWindow();
        });
    }
}
