import javax.swing.*;
import java.awt.*;

public class Ventana extends JFrame {

        private Buffer buffer;

        private JPanel[] espaciosBuffer;

        private JLabel[] estadosProductores;
        private JLabel[] estadosConsumidores;

        private JLabel contador;

        private Productor[] productores;
        private Consumidor[] consumidores;

        private int cantidadProductores;
        private int cantidadConsumidores;
        private int capacidadBuffer;

        private JButton iniciar;
        private JButton detener;

        public Ventana(
                        Buffer buffer,
                        int cantidadProductores,
                        int cantidadConsumidores,
                        int capacidadBuffer) {

                this.buffer = buffer;
                this.cantidadProductores = cantidadProductores;
                this.cantidadConsumidores = cantidadConsumidores;
                this.capacidadBuffer = capacidadBuffer;

                setTitle("Sistema Productor - Consumidor");
                setSize(1200, 700);
                setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                setLocationRelativeTo(null);

                JPanel panelPrincipal = new JPanel(
                                new BorderLayout(10, 10));

                panelPrincipal.setBorder(
                                BorderFactory.createEmptyBorder(
                                                15, 15, 15, 15));

                JLabel titulo = new JLabel(
                                "SISTEMA PRODUCTOR - CONSUMIDOR",
                                SwingConstants.CENTER);

                titulo.setFont(
                                new Font(
                                                "Arial",
                                                Font.BOLD,
                                                26));

                panelPrincipal.add(
                                titulo,
                                BorderLayout.NORTH);

                JPanel panelCentro = new JPanel(
                                new BorderLayout(15, 10));

                JPanel panelProductor = new JPanel(
                                new BorderLayout(5, 5));

                panelProductor.setBorder(
                                BorderFactory.createTitledBorder(
                                                "PRODUCTORES"));

                ImageIcon iconoProductor = new ImageIcon("productor.png");

                Image imagenProductor = iconoProductor.getImage()
                                .getScaledInstance(
                                                150,
                                                150,
                                                Image.SCALE_SMOOTH);

                JLabel dibujoProductor = new JLabel(
                                new ImageIcon(imagenProductor));

                dibujoProductor.setHorizontalAlignment(
                                SwingConstants.CENTER);

                panelProductor.add(
                                dibujoProductor,
                                BorderLayout.NORTH);

                JPanel estadosP = new JPanel(
                                new GridLayout(cantidadProductores, 1, 5, 5));

                estadosProductores = new JLabel[cantidadProductores];

                for (int i = 0; i < cantidadProductores; i++) {

                        estadosProductores[i] = new JLabel(
                                        "Productor " +
                                                        (i + 1) +
                                                        ": Esperando",
                                        SwingConstants.CENTER);

                        estadosProductores[i].setFont(
                                        new Font(
                                                        "Arial",
                                                        Font.BOLD,
                                                        14

                                        )

                        );

                        estadosP.add(
                                        estadosProductores[i]

                        );

                }

                panelProductor.add(
                                estadosP,
                                BorderLayout.CENTER);

                JPanel panelBuffer = new JPanel(
                                new BorderLayout(10, 10));

                panelBuffer.setBorder(
                                BorderFactory.createTitledBorder(
                                                "BUFFER"));

                JLabel tituloBuffer = new JLabel(
                                "CAPACIDAD: " + capacidadBuffer,
                                SwingConstants.CENTER);

                tituloBuffer.setFont(
                                new Font(
                                                "Arial",
                                                Font.BOLD,
                                                20

                                )

                );

                panelBuffer.add(
                                tituloBuffer,
                                BorderLayout.NORTH

                );

                JPanel espacios = new JPanel(
                                new GridLayout(
                                                1,
                                                capacidadBuffer,
                                                8,
                                                8

                                )

                );

                espaciosBuffer = new JPanel[capacidadBuffer];

                for (int i = 0; i < capacidadBuffer; i++) {

                        JPanel espacio = new JPanel(
                                        new BorderLayout());

                        espacio.setBorder(
                                        BorderFactory.createLineBorder(
                                                        Color.BLACK,
                                                        2

                                        )

                        );

                        espacio.setBackground(
                                        Color.WHITE

                        );

                        JLabel texto = new JLabel(
                                        "VACÍO",
                                        SwingConstants.CENTER

                        );

                        texto.setFont(
                                        new Font(
                                                        "Arial",
                                                        Font.BOLD,
                                                        14

                                        )

                        );

                        espacio.add(
                                        texto,
                                        BorderLayout.CENTER

                        );

                        espaciosBuffer[i] = espacio;
                        espacios.add(espacio);

                }

                panelBuffer.add(
                                espacios,
                                BorderLayout.CENTER

                );

                contador = new JLabel(
                                "Buffer: 0 / " + capacidadBuffer,
                                SwingConstants.CENTER

                );

                contador.setFont(
                                new Font(
                                                "Arial",
                                                Font.BOLD,
                                                18

                                )

                );

                panelBuffer.add(
                                contador,
                                BorderLayout.SOUTH

                );

                JPanel panelConsumidor = new JPanel(
                                new BorderLayout(5, 5)

                );

                panelConsumidor.setBorder(
                                BorderFactory.createTitledBorder(
                                                "CONSUMIDORES"

                                )

                );

                ImageIcon iconoConsumidor = new ImageIcon("consumidor.png");

                Image imagenConsumidor = iconoConsumidor.getImage()
                                .getScaledInstance(
                                                150,
                                                150,
                                                Image.SCALE_SMOOTH

                                );

                JLabel dibujoConsumidor = new JLabel(
                                new ImageIcon(
                                                imagenConsumidor

                                )

                );

                dibujoConsumidor.setHorizontalAlignment(
                                SwingConstants.CENTER

                );

                panelConsumidor.add(
                                dibujoConsumidor,
                                BorderLayout.NORTH

                );

                JPanel estadosC = new JPanel(
                                new GridLayout(cantidadConsumidores, 1, 5, 5)

                );

                estadosConsumidores = new JLabel[cantidadConsumidores];

                for (int i = 0; i < cantidadConsumidores; i++) {

                        estadosConsumidores[i] = new JLabel(
                                        "Consumidor " +
                                                        (i + 1) +
                                                        ": Esperando",
                                        SwingConstants.CENTER

                        );

                        estadosConsumidores[i].setFont(
                                        new Font(
                                                        "Arial",
                                                        Font.BOLD,
                                                        14

                                        )

                        );

                        estadosC.add(
                                        estadosConsumidores[i]

                        );

                }

                panelConsumidor.add(
                                estadosC,
                                BorderLayout.CENTER

                );

                panelCentro.add(
                                panelProductor,
                                BorderLayout.WEST

                );

                panelCentro.add(
                                panelBuffer,
                                BorderLayout.CENTER

                );

                panelCentro.add(
                                panelConsumidor,
                                BorderLayout.EAST

                );

                panelPrincipal.add(
                                panelCentro,
                                BorderLayout.CENTER

                );

                JPanel panelBotones = new JPanel();

                iniciar = new JButton(
                                "INICIAR"

                );

                iniciar.setFont(
                                new Font(
                                                "Arial",
                                                Font.BOLD,
                                                18

                                )

                );

                detener = new JButton(
                                "DETENER"

                );

                detener.setFont(
                                new Font(
                                                "Arial",
                                                Font.BOLD,
                                                18

                                )

                );

                detener.setEnabled(false);

                panelBotones.add(iniciar);
                panelBotones.add(detener);

                panelPrincipal.add(
                                panelBotones,
                                BorderLayout.SOUTH

                );

                iniciar.addActionListener(e -> {

                        iniciarSistema();

                        iniciar.setEnabled(false);
                        detener.setEnabled(true);

                });

                detener.addActionListener(e -> {

                        detenerSistema();

                        iniciar.setEnabled(true);
                        detener.setEnabled(false);

                });

                add(panelPrincipal);

        }

        private void iniciarSistema() {

                productores = new Productor[cantidadProductores];
                consumidores = new Consumidor[cantidadConsumidores];

                for (int i = 0; i < cantidadProductores; i++) {
                        productores[i] = new Productor(
                                        i + 1,
                                        buffer,
                                        this

                        );

                        productores[i].start();
                }

                for (int i = 0; i < cantidadConsumidores; i++) {
                        consumidores[i] = new Consumidor(
                                        i + 1,
                                        buffer,
                                        this

                        );

                        consumidores[i].start();
                }

        }

        private void detenerSistema() {

                if (productores != null) {
                        for (Productor productor : productores) {
                                if (productor != null) {
                                        productor.interrupt();
                                }
                        }
                }

                if (consumidores != null) {
                        for (Consumidor consumidor : consumidores) {
                                if (consumidor != null) {
                                        consumidor.interrupt();
                                }
                        }
                }

                for (int i = 0; i < cantidadProductores; i++) {
                        actualizarEstadoProductor(
                                        i,
                                        "Detenido"

                        );
                }

                for (int i = 0; i < cantidadConsumidores; i++) {
                        actualizarEstadoConsumidor(
                                        i,
                                        "Detenido"

                        );
                }
        }

        public void actualizarBuffer() {

                SwingUtilities.invokeLater(() -> {

                        int cantidad = buffer.getCantidad();

                        contador.setText(
                                        "Buffer: " +
                                                        cantidad +
                                                        " / " +
                                                        capacidadBuffer

                        );

                        for (int i = 0; i < capacidadBuffer; i++) {

                                JPanel espacio = espaciosBuffer[i];

                                espacio.removeAll();

                                Pedido pedido = buffer.getPedido(i);

                                JLabel texto;

                                if (pedido != null) {

                                        texto = new JLabel(
                                                        "<html><center>" +
                                                                        "<b>PEDIDO #" +
                                                                        pedido.getId() +
                                                                        "</b><br><br>" +
                                                                        pedido.getProducto() +
                                                                        "</center></html>",
                                                        SwingConstants.CENTER

                                        );

                                        espacio.setBackground(
                                                        new Color(
                                                                        144,
                                                                        238,
                                                                        144

                                                        )

                                        );

                                } else {

                                        texto = new JLabel(
                                                        "VACÍO",
                                                        SwingConstants.CENTER

                                        );

                                        espacio.setBackground(
                                                        Color.WHITE

                                        );

                                }

                                texto.setFont(
                                                new Font(
                                                                "Arial",
                                                                Font.BOLD,
                                                                14

                                                )

                                );

                                espacio.add(
                                                texto,
                                                BorderLayout.CENTER

                                );

                                espacio.revalidate();
                                espacio.repaint();

                        }

                });

        }

        public void actualizarEstadoProductor(
                        int id,
                        String estado

        ) {

                SwingUtilities.invokeLater(() -> {

                        if (id >= 1 &&
                                        id <= estadosProductores.length

                        ) {

                                estadosProductores[id - 1]
                                                .setText(
                                                                "Productor " +
                                                                                id +
                                                                                ": " +
                                                                                estado

                                                );

                        }

                });

        }

        public void actualizarEstadoConsumidor(
                        int id,
                        String estado

        ) {

                SwingUtilities.invokeLater(() -> {

                        if (id >= 1 &&
                                        id <= estadosConsumidores.length

                        ) {

                                estadosConsumidores[id - 1]
                                                .setText(
                                                                "Consumidor " +
                                                                                id +
                                                                                ": " +
                                                                                estado

                                                );

                        }

                });

        }

}