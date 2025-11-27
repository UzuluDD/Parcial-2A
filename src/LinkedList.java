public class LinkedList {
    private Node cabeza;
    private int tamano;

    public LinkedList() {
        this.cabeza = null;
        this.tamano = 0;
    }

    public void agregar(Object obj) {
        Node nuevo = new Node(obj);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Node actual = cabeza;
            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nuevo);
            nuevo.setAnterior(actual);
        }
        tamano++;
    }

    public void agregarAlInicio(Object dato) {
        Node nuevo = new Node(dato);
        nuevo.setSiguiente(this.cabeza);
        this.cabeza = nuevo;             
        this.tamano++;
    }

    public Object obtener(int indice) {
        if (indice < 0 || indice >= tamano) {
            return null; 
        }
        
        Node actual = cabeza;
        for (int i = 0; i < indice; i++) {
            actual = actual.getSiguiente();
        }
        return actual.getDato();
    }

    public void eliminar(Object dato) {
        if (cabeza == null) return;

        if (cabeza.getDato().equals(dato)) {
            cabeza = cabeza.getSiguiente();
            tamano--;
            return;
        }

        Node actual = cabeza;
        while (actual.getSiguiente() != null) {
            if (actual.getSiguiente().getDato().equals(dato)) {
                actual.setSiguiente(actual.getSiguiente().getSiguiente());
                tamano--;
                return;
            }
            actual = actual.getSiguiente();
        }
    }

    public void eliminarPrimero() {
        if (this.cabeza != null) {
            this.cabeza = this.cabeza.getSiguiente();
            this.tamano--;
        }
    }

    public void vaciar() {
        this.cabeza = null;
        this.tamano = 0;
    }

    public boolean contiene(Object dato) {
        Node actual = cabeza;
        while (actual != null) {
            if (actual.getDato().equals(dato)) {
                return true;
            }
            actual = actual.getSiguiente();
        }
        return false;
    }

    public boolean esVacia() {
        return cabeza == null;
    }
    
    public int getTamano() {
        return tamano;
    }

    public Node getCabeza() { return cabeza; }

    public Object[] convertirAArray() {
        int tamano = 0;
        Node actual = cabeza;
        while (actual != null) {
            tamano++;
            actual = actual.getSiguiente();
        }
        Object[] array = new Object[tamano];
        actual = cabeza;
        int indice = 0;
        while (actual != null) {
            array[indice] = actual.getDato();
            actual = actual.getSiguiente();
            indice++;
        }
        return array;
    }
}