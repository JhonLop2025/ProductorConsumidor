import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.ReentrantLock;

public class Buffer {

    // Capacidad máxima del buffer
    private final int capacidad = 5;

    // Cola donde se almacenan los pedidos
    private final Queue<Pedido> cola = new LinkedList<>();

    // Controla los espacios libres
    private final Semaphore espaciosDisponibles =
            new Semaphore(capacidad);

    // Controla los pedidos que existen
    private final Semaphore elementosDisponibles =
            new Semaphore(0);

    // Mutex para proteger la cola
    private final ReentrantLock mutex =
            new ReentrantLock();


    // ==========================================
    // PRODUCTOR
    // ==========================================

    public void producir(Pedido pedido)
            throws InterruptedException {

        // Esperar hasta que exista un espacio
        espaciosDisponibles.acquire();

        // Entrar a la sección crítica
        mutex.lock();

        try {

            cola.add(pedido);

        } finally {

            mutex.unlock();
        }

        // Avisar que hay un nuevo elemento
        elementosDisponibles.release();
    }


    // ==========================================
    // CONSUMIDOR
    // ==========================================

    public Pedido consumir()
            throws InterruptedException {

        // Esperar hasta que exista un pedido
        elementosDisponibles.acquire();

        Pedido pedido;

        // Entrar a la sección crítica
        mutex.lock();

        try {

            pedido = cola.poll();

        } finally {

            mutex.unlock();
        }

        // Se libera un espacio
        espaciosDisponibles.release();

        return pedido;
    }


    // ==========================================
    // CONSULTAR CANTIDAD
    // ==========================================

    public int getCantidad() {

        mutex.lock();

        try {

            return cola.size();

        } finally {

            mutex.unlock();
        }
    }


    // ==========================================
    // OBTENER PEDIDO POR POSICIÓN
    // ==========================================

    public Pedido getPedido(int posicion) {

        mutex.lock();

        try {

            if (posicion >= cola.size()) {
                return null;
            }

            return cola.stream()
                    .skip(posicion)
                    .findFirst()
                    .orElse(null);

        } finally {

            mutex.unlock();
        }
    }
}