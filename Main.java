import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        Buffer buffer = new Buffer();

        SwingUtilities.invokeLater(() -> {

            Ventana ventana = new Ventana(buffer);

            ventana.setVisible(true);

        });
    }
}