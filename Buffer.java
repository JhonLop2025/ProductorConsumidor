import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.ReentrantLock;

public class Buffer {

    private final int capacidad;

    private final Queue<Pedido> cola = new LinkedList<>();

    private final Semaphore espaciosDisponibles;

    private final Semaphore elementosDisponibles = new Semaphore(0);

    private final ReentrantLock mutex = new ReentrantLock();

    public Buffer(int capacidad) {
        this.capacidad = capacidad;

        espaciosDisponibles = new Semaphore(capacidad);
    }

    public void producir(Pedido pedido)
            throws InterruptedException {

        espaciosDisponibles.acquire();

        mutex.lock();

        try {

            cola.add(pedido);

        } finally {

            mutex.unlock();
        }

        elementosDisponibles.release();
    }

    public Pedido consumir()
            throws InterruptedException {

        elementosDisponibles.acquire();

        Pedido pedido;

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

    public int getCantidad() {

        mutex.lock();

        try {

            return cola.size();

        } finally {

            mutex.unlock();
        }
    }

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