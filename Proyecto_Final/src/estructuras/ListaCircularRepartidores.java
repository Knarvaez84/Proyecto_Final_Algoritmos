package estructuras;

import modelo.Repartidor;

/** Lista circular simplemente enlazada para administrar y rotar repartidores. */
public class ListaCircularRepartidores {
    private NodoRepartidor primero;
    // Indica el próximo nodo que se revisará para asignar una entrega.
    private NodoRepartidor actual;
    private int tamanio;

    public ListaCircularRepartidores() {
        primero = null;
        actual = null;
        tamanio = 0;
    }

    public boolean estaVacia() {
        return primero == null;
    }

    public int getTamanio() {
        return tamanio;
    }

    public boolean insertar(Repartidor repartidor) {
        if (repartidor == null || buscar(repartidor.getCodigo()) != null) {
            return false;
        }

        NodoRepartidor nuevo = new NodoRepartidor(repartidor);
        if (primero == null) {
            primero = nuevo;
            nuevo.setSiguiente(primero); // El primer nodo se apunta a sí mismo.
            actual = primero;
        } else {
            NodoRepartidor ultimo = primero;
            while (ultimo.getSiguiente() != primero) {
                ultimo = ultimo.getSiguiente();
            }
            ultimo.setSiguiente(nuevo);
            nuevo.setSiguiente(primero); // Se conserva el enlace circular.
        }
        tamanio++;
        return true;
    }

    public void mostrar() {
        if (estaVacia()) {
            System.out.println("No hay repartidores registrados.");
            return;
        }

        NodoRepartidor recorrido = primero;
        int numero = 1;
        do {
            System.out.println(numero + ". " + recorrido.getDato());
            recorrido = recorrido.getSiguiente();
            numero++;
        } while (recorrido != primero);
    }

    public Repartidor buscar(String codigo) {
        if (estaVacia() || codigo == null) {
            return null;
        }
        NodoRepartidor recorrido = primero;
        do {
            if (recorrido.getDato().getCodigo().equalsIgnoreCase(codigo)) {
                return recorrido.getDato();
            }
            recorrido = recorrido.getSiguiente();
        } while (recorrido != primero);
        return null;
    }

    public boolean cambiarDisponibilidad(String codigo, boolean disponible) {
        Repartidor repartidor = buscar(codigo);
        if (repartidor == null) {
            return false;
        }
        repartidor.setDisponible(disponible);
        return true;
    }

    public boolean eliminar(String codigo) {
        if (estaVacia() || codigo == null) {
            return false;
        }

        NodoRepartidor anterior = null;
        NodoRepartidor recorrido = primero;
        do {
            if (recorrido.getDato().getCodigo().equalsIgnoreCase(codigo)) {
                if (tamanio == 1) {
                    primero = null;
                    actual = null;
                } else {
                    if (anterior == null) {
                        NodoRepartidor ultimo = primero;
                        while (ultimo.getSiguiente() != primero) {
                            ultimo = ultimo.getSiguiente();
                        }
                        primero = primero.getSiguiente();
                        ultimo.setSiguiente(primero);
                    } else {
                        anterior.setSiguiente(recorrido.getSiguiente());
                    }
                    if (actual == recorrido) {
                        actual = recorrido.getSiguiente();
                    }
                }
                tamanio--;
                return true;
            }
            anterior = recorrido;
            recorrido = recorrido.getSiguiente();
        } while (recorrido != primero);
        return false;
    }

    /**
     * Devuelve el siguiente repartidor disponible y mueve el turno al nodo
     * siguiente. Si ninguno está disponible, devuelve null.
     */
    public Repartidor asignarSiguienteDisponible() {
        if (estaVacia()) {
            return null;
        }

        NodoRepartidor recorrido = actual;
        for (int i = 0; i < tamanio; i++) {
            if (recorrido.getDato().isDisponible()) {
                Repartidor seleccionado = recorrido.getDato();
                actual = recorrido.getSiguiente();
                return seleccionado;
            }
            recorrido = recorrido.getSiguiente();
        }
        return null;
    }
}
