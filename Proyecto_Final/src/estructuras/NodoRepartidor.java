package estructuras;

import modelo.Repartidor;

/** Nodo utilizado por la lista circular de repartidores. */
public class NodoRepartidor {
    private Repartidor dato;
    private NodoRepartidor siguiente;

    public NodoRepartidor(Repartidor dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    public Repartidor getDato() {
        return dato;
    }

    public NodoRepartidor getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoRepartidor siguiente) {
        this.siguiente = siguiente;
    }
}
