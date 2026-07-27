package Estructura;

import modelo.Libro;

public class PilaDevoluciones {
    
    // Clase interna que actúa como el nodo de la Pila
    private static class Nodo {
        Libro libro;
        Nodo siguiente;

        Nodo(Libro libro) {
            this.libro = libro;
            this.siguiente = null;
        }
    }

    private Nodo tope;
    private int tamano;

    public PilaDevoluciones() {
        this.tope = null;
        this.tamano = 0;
    }

    // Operación Push: Apila un libro que se acaba de registrar o devolver
    public void apilar(Libro libro) {
        Nodo nuevo = new Nodo(libro);
        nuevo.siguiente = tope;
        tope = nuevo;
        tamano++;
    }

    // Operación Pop: Desapila el último libro de la pila
    public Libro desapilar() {
        if (estaVacia()) {
            return null;
        }
        Libro libro = tope.libro;
        tope = tope.siguiente;
        tamano--;
        return libro;
    }

    /**
     * MÈTODO VERIFICADOR (Peek)
     * Permite observar el libro que está en la cima (tope) de la pila 
     * sin removerlo de la estructura de datos.
     */
    public Libro verTope() {
        if (estaVacia()) {
            return null;
        }
        return tope.libro;
    }

    public boolean estaVacia() {
        return tope == null;
    }

    public int getTamano() {
        return tamano;
    }
}