// Clase base para la gestión de memoria dinámica
// Se usa Object para que el nodo pueda guardar tanto textos como números
class Nodo {
    Object dato;
    Nodo siguiente;

    public Nodo(Object dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}

// Estructura Pila (LIFO) implementada con punteros
class Pila {
    private Nodo cima; // Solo necesitamos conocer el elemento superior

    public Pila() {
        this.cima = null;
    }

    public boolean estaVacia() {
        return cima == null;
    }

    // Inserción por la cabeza (cima)
    // El nuevo nodo se convierte en la cima y apunta al antiguo nodo
    public void apilar(Object dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.siguiente = cima;
        cima = nuevo;
    }

    // Extracción por la cima
    public Object desapilar() {
        if (estaVacia()) return null;
        
        Object info = cima.dato;
        cima = cima.siguiente;
        return info;
    }
}

// Estructura Cola (FIFO) con doble puntero
// Se mantiene referencia al inicio y al final
class Cola {
    private Nodo frente;
    private Nodo finalCola;

    public Cola() {
        frente = null;
        finalCola = null;
    }

    public boolean estaVacia() {
        return frente == null;
    }

    // Inserción por el final
    public void encolar(Object dato) {
        Nodo nuevo = new Nodo(dato);
        if (estaVacia()) {
            frente = nuevo;
            finalCola = nuevo;
        } else {
            finalCola.siguiente = nuevo;
            finalCola = nuevo;
        }
    }

    // Extracción por el frente
    // Similar a la pila, se avanza el puntero para eliminar el nodo lógico
    public Object desencolar() {
        if (estaVacia()) return null;

        Object info = frente.dato;
        frente = frente.siguiente;
        
        // Si la cola se vacía, el final también debe ser null
        if (frente == null) {
            finalCola = null;
        }
        return info;
    }
}