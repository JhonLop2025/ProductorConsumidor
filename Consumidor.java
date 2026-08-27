public class Consumidor extends Thread {

    private int id;
    private Buffer buffer;
    private Ventana ventana;

    public Consumidor(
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
                // CONSUMIDOR ESPERANDO
                // ==========================

                ventana.actualizarEstadoConsumidor(
                        id,
                        "Esperando..."
                );

                // Esperar antes de buscar
                Thread.sleep(7000);

                // ==========================
                // BUSCAR PEDIDO
                // ==========================

                ventana.actualizarEstadoConsumidor(
                        id,
                        "Buscando pedido..."
                );

                Pedido pedido =
                        buffer.consumir();

                // ==========================
                // PROCESANDO PEDIDO
                // ==========================

                ventana.actualizarEstadoConsumidor(
                        id,
                        "Consumió Pedido #" +
                        pedido.getId()
                );

                ventana.actualizarBuffer();

                // Simular procesamiento
                Thread.sleep(3000);

            } catch (InterruptedException e) {

                break;
            }
        }

        ventana.actualizarEstadoConsumidor(
                id,
                "Detenido"
        );
    }
}