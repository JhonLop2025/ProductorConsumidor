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

            

                ventana.actualizarEstadoConsumidor(
                        id,
                        "Esperando..."
                );

                Thread.sleep(4000);


                ventana.actualizarEstadoConsumidor(
                        id,
                        "Buscando pedido..."
                );

                Pedido pedido =
                        buffer.consumir();

                ventana.actualizarEstadoConsumidor(
                        id,
                        "Consumió Pedido #" +
                        pedido.getId()
                );

                ventana.actualizarBuffer();

                Thread.sleep(1800);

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