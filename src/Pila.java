public class Pila {
    private Node tope;

    public Pila() {
        this.tope = null;
    }

    public void insertar(Object dato) {
        Node nuevo = new Node(dato);
        nuevo.setSiguiente(this.tope); 
        this.tope = nuevo;
    }


    public Object quitar() {
        if (esVacia()) {
            return null;
        }
        Object dato = tope.getDato();
        tope = tope.getSiguiente();
        return dato;
    }

    public Object verTope() {
        return esVacia() ? null : tope.getDato();
    }

    public boolean esVacia() {
        return tope == null;
    }
}