import javax.swing.*;
import java.awt.*;

public class Log extends JFrame {

    public Log() {
        setTitle("Ekran Logowania");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel panelGlowny = new JPanel();
        panelGlowny.setLayout(new GridLayout(2, 2));

        JLabel labelUzytkownik = new JLabel("Użytkownik:");
        JTextField textFieldUzytkownik = new JTextField();
        JLabel labelHaslo = new JLabel("Hasło:");
        JPasswordField passwordFieldHaslo = new JPasswordField();

        panelGlowny.add(labelUzytkownik);
        panelGlowny.add(textFieldUzytkownik);
        panelGlowny.add(labelHaslo);
        panelGlowny.add(passwordFieldHaslo);

        add(panelGlowny, BorderLayout.CENTER);

        JPanel panelPrzyciski = new JPanel();
        panelPrzyciski.setLayout(new FlowLayout(FlowLayout.CENTER));

        JButton buttonZaloguj = new JButton("Zaloguj");
        JButton buttonAnuluj = new JButton("Anuluj");

        panelPrzyciski.add(buttonZaloguj);
        panelPrzyciski.add(buttonAnuluj);

        add(panelPrzyciski, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Log());
    }
}
