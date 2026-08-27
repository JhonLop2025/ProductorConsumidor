public class Pedido {

    private int id;
    private String producto;

    public Pedido(int id, String producto) {
        this.id = id;
        this.producto = producto;
    }

    public int getId() {
        return id;
    }

    public String getProducto() {
        return producto;
    }

    @Override
    public String toString() {
        return "Pedido #" + id + " - " + producto;
    }
}