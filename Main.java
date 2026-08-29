import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        int productores = 2;
        int consumidores = 2;
        int capacidadBuffer = 5;

        try {

            productores = Integer.parseInt(
                    JOptionPane.showInputDialog(
                            null,
                            "¿Cuántos productores deseas?",
                            "Configuración",
                            JOptionPane.QUESTION_MESSAGE

                    )

            );

            consumidores = Integer.parseInt(
                    JOptionPane.showInputDialog(
                            null,
                            "¿Cuántos consumidores deseas?",
                            "Configuración",
                            JOptionPane.QUESTION_MESSAGE

                    )

            );

            capacidadBuffer = Integer.parseInt(
                    JOptionPane.showInputDialog(
                            null,
                            "¿Qué capacidad tendrá el buffer?",
                            "Configuración",
                            JOptionPane.QUESTION_MESSAGE

                    )

            );

            if (productores <= 0 ||
                    consumidores <= 0 ||
                    capacidadBuffer <= 0) {

                throw new NumberFormatException();

            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Los valores deben ser números mayores que 0.",
                    "Configuración inválida",
                    JOptionPane.ERROR_MESSAGE

            );

            return;

        }

        final int cantidadProductores = productores;
        final int cantidadConsumidores = consumidores;
        final int capacidad = capacidadBuffer;

        SwingUtilities.invokeLater(() -> {

            Buffer buffer = new Buffer(capacidad);

            Ventana ventana = new Ventana(
                    buffer,
                    cantidadProductores,
                    cantidadConsumidores,
                    capacidad

            );

            ventana.setVisible(true);

        });

    }

}