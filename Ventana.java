import javax.swing.*;
import java.awt.*;

public class Ventana extends JFrame {

    private Buffer buffer;

    private JPanel[] espaciosBuffer;

    private JLabel[] estadosProductores;
    private JLabel[] estadosConsumidores;

    private JLabel contador;

    // Hilos
    private Productor productor1;
    private Productor productor2;

    private Consumidor consumidor1;
    private Consumidor consumidor2;

    // Botones
    private JButton iniciar;
    private JButton detener;

    public Ventana(Buffer buffer) {

        this.buffer = buffer;

        setTitle("Sistema Productor - Consumidor");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // ==========================================
        // PANEL PRINCIPAL
        // ==========================================

        JPanel panelPrincipal = new JPanel(
                new BorderLayout(10, 10)
        );

        panelPrincipal.setBorder(
                BorderFactory.createEmptyBorder(
                        15, 15, 15, 15
                )
        );

        // ==========================================
        // TÍTULO
        // ==========================================

        JLabel titulo = new JLabel(
                "SISTEMA PRODUCTOR - CONSUMIDOR",
                SwingConstants.CENTER
        );

        titulo.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        26
                )
        );

        panelPrincipal.add(
                titulo,
                BorderLayout.NORTH
        );

        // ==========================================
        // PANEL CENTRAL
        // ==========================================

        JPanel panelCentro = new JPanel(
                new BorderLayout(15, 10)
        );

        // ==========================================
        // PRODUCTOR
        // ==========================================

        JPanel panelProductor = new JPanel(
                new BorderLayout(5, 5)
        );

        panelProductor.setBorder(
                BorderFactory.createTitledBorder(
                        "PRODUCTORES"
                )
        );

        // Imagen productor
        ImageIcon iconoProductor =
                new ImageIcon("productor.png");

        Image imagenProductor =
                iconoProductor.getImage()
                        .getScaledInstance(
                                150,
                                150,
                                Image.SCALE_SMOOTH
                        );

        JLabel dibujoProductor =
                new JLabel(
                        new ImageIcon(imagenProductor)
                );

        dibujoProductor.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        panelProductor.add(
                dibujoProductor,
                BorderLayout.NORTH
        );

        // Estados productores
        JPanel estadosP = new JPanel(
                new GridLayout(2, 1, 5, 5)
        );

        estadosProductores = new JLabel[2];

        for (int i = 0; i < 2; i++) {

            estadosProductores[i] =
                    new JLabel(
                            "Productor " +
                            (i + 1) +
                            ": Esperando",
                            SwingConstants.CENTER
                    );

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
                BorderLayout.CENTER
        );

        // ==========================================
        // BUFFER
        // ==========================================

        JPanel panelBuffer = new JPanel(
                new BorderLayout(10, 10)
        );

        panelBuffer.setBorder(
                BorderFactory.createTitledBorder(
                        "BUFFER"
                )
        );

        JLabel tituloBuffer = new JLabel(
                "CAPACIDAD: 5",
                SwingConstants.CENTER
        );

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

        // Espacios del buffer

        JPanel espacios = new JPanel(
                new GridLayout(
                        1,
                        5,
                        8,
                        8
                )
        );

        espaciosBuffer = new JPanel[5];

        for (int i = 0; i < 5; i++) {

            JPanel espacio = new JPanel(
                    new BorderLayout()
            );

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

        // Contador

        contador = new JLabel(
                "Buffer: 0 / 5",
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

        // ==========================================
        // CONSUMIDOR
        // ==========================================

        JPanel panelConsumidor = new JPanel(
                new BorderLayout(5, 5)
        );

        panelConsumidor.setBorder(
                BorderFactory.createTitledBorder(
                        "CONSUMIDORES"
                )
        );

        // Imagen consumidor

        ImageIcon iconoConsumidor =
                new ImageIcon("consumidor.png");

        Image imagenConsumidor =
                iconoConsumidor.getImage()
                        .getScaledInstance(
                                150,
                                150,
                                Image.SCALE_SMOOTH
                        );

        JLabel dibujoConsumidor =
                new JLabel(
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

        // Estados consumidores

        JPanel estadosC = new JPanel(
                new GridLayout(2, 1, 5, 5)
        );

        estadosConsumidores = new JLabel[2];

        for (int i = 0; i < 2; i++) {

            estadosConsumidores[i] =
                    new JLabel(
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

        // ==========================================
        // AGREGAR PRODUCTOR - BUFFER - CONSUMIDOR
        // ==========================================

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

        // ==========================================
        // BOTONES
        // ==========================================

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

        // ==========================================
        // BOTÓN INICIAR
        // ==========================================

        iniciar.addActionListener(e -> {

            iniciarSistema();

            iniciar.setEnabled(false);
            detener.setEnabled(true);
        });

        // ==========================================
        // BOTÓN DETENER
        // ==========================================

        detener.addActionListener(e -> {

            detenerSistema();

            iniciar.setEnabled(true);
            detener.setEnabled(false);
        });

        // ==========================================
        // MOSTRAR VENTANA
        // ==========================================

        add(panelPrincipal);
    }

    // ==========================================
    // INICIAR SISTEMA
    // ==========================================

    private void iniciarSistema() {

        productor1 =
                new Productor(
                        1,
                        buffer,
                        this
                );

        productor2 =
                new Productor(
                        2,
                        buffer,
                        this
                );

        consumidor1 =
                new Consumidor(
                        1,
                        buffer,
                        this
                );

        consumidor2 =
                new Consumidor(
                        2,
                        buffer,
                        this
                );

        productor1.start();
        productor2.start();

        consumidor1.start();
        consumidor2.start();
    }

    // ==========================================
    // DETENER SISTEMA
    // ==========================================

    private void detenerSistema() {

        if (productor1 != null) {
            productor1.interrupt();
        }

        if (productor2 != null) {
            productor2.interrupt();
        }

        if (consumidor1 != null) {
            consumidor1.interrupt();
        }

        if (consumidor2 != null) {
            consumidor2.interrupt();
        }

        actualizarEstadoProductor(
                1,
                "Detenido"
        );

        actualizarEstadoProductor(
                2,
                "Detenido"
        );

        actualizarEstadoConsumidor(
                1,
                "Detenido"
        );

        actualizarEstadoConsumidor(
                2,
                "Detenido"
        );
    }

    // ==========================================
    // ACTUALIZAR BUFFER
    // ==========================================

    public void actualizarBuffer() {

        SwingUtilities.invokeLater(() -> {

            int cantidad =
                    buffer.getCantidad();

            contador.setText(
                    "Buffer: " +
                    cantidad +
                    " / 5"
            );

            for (int i = 0; i < 5; i++) {

                JPanel espacio =
                        espaciosBuffer[i];

                espacio.removeAll();

                Pedido pedido =
                        buffer.getPedido(i);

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

    // ==========================================
    // ACTUALIZAR PRODUCTOR
    // ==========================================

    public void actualizarEstadoProductor(
            int id,
            String estado
    ) {

        SwingUtilities.invokeLater(() -> {

            if (
                    id >= 1 &&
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

    // ==========================================
    // ACTUALIZAR CONSUMIDOR
    // ==========================================

    public void actualizarEstadoConsumidor(
            int id,
            String estado
    ) {

        SwingUtilities.invokeLater(() -> {

            if (
                    id >= 1 &&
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