import java.util.Random;

public class Productor extends Thread {

    private int id;
    private Buffer buffer;
    private Ventana ventana;

    private static int contadorPedidos = 1;

    private Random random = new Random();

    public Productor(
            int id,
            Buffer buffer,
            Ventana ventana
    ) {

        this.id = id;
        this.buffer = buffer;
        this.ventana = ventana;
    }

    @Override
    public void run() {

        while (!isInterrupted()) {

            try {

                // ==========================
                // PRODUCTOR TRABAJANDO
                // ==========================

                ventana.actualizarEstadoProductor(
                        id,
                        "Trabajando..."
                );

                // Simular tiempo de producción
                Thread.sleep(4000);

                // ==========================
                // CREAR PEDIDO
                // ==========================

                int numeroPedido;

                synchronized (Productor.class) {

                    numeroPedido =
                            contadorPedidos++;
                }

                String[] productos = {

                        "Hamburguesa",
                        "Pizza",
                        "Tacos",
                        "Refresco",
                        "Papas"
                };

                String producto =
                        productos[
                                random.nextInt(
                                        productos.length
                                )
                        ];

                Pedido pedido =
                        new Pedido(
                                numeroPedido,
                                producto
                        );

                // ==========================
                // ESPERAR ESPACIO
                // ==========================

                ventana.actualizarEstadoProductor(
                        id,
                        "Esperando espacio..."
                );

                buffer.producir(pedido);

                // ==========================
                // PEDIDO PRODUCIDO
                // ==========================

                ventana.actualizarEstadoProductor(
                        id,
                        "Produjo Pedido #" +
                        pedido.getId()
                );

                ventana.actualizarBuffer();

            } catch (InterruptedException e) {

                break;
            }
        }

        ventana.actualizarEstadoProductor(
                id,
                "Detenido"
        );
    }
}