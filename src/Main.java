import view.TelaPDV;
import javax.swing.*;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TelaPDV tela = new TelaPDV();
            tela.setVisible(true);
        });
    }
}
