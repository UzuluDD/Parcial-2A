public class Node {
    private Object dato;
    private Node siguiente;
    private Node anterior;

    public Node(Object dato) {
        this.dato = dato;
        this.siguiente = null;
        this.anterior = null;
    }

    public Object getDato() { return dato; }
    public void setDato(Object dato) { this.dato = dato; }

    public Node getSiguiente() { return siguiente; }
    public void setSiguiente(Node siguiente) { this.siguiente = siguiente; }
    
    public Node getAnterior() { return anterior; }
    public void setAnterior(Node anterior) { this.anterior = anterior; }
}