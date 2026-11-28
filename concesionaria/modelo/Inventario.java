package concesionaria.modelo;

import java.io.Serializable; // Permite guardar este objeto completo en un archivo.
import java.util.ArrayList; // Coleccion interna donde se guardan los elementos.
import java.util.Iterator; // Permite recorrer los elementos.

public class Inventario<T> implements Iterable<T>, Serializable { // Contenedor generico y serializable.

    private static final long serialVersionUID = 1L; // Version de la estructura serializada.
    private ArrayList<T> elementos = new ArrayList<>(); // Lista que almacena elementos del tipo T.

    public void agregar(T elemento) { // Agrega un elemento a la coleccion.
        elementos.add(elemento); // Inserta el elemento al final de la lista.
    } // Fin de agregar().

    public boolean contiene(T elemento) { // Comprueba si la lista ya tiene el elemento.
        return elementos.contains(elemento); // La comparacion utiliza equals().
    } // Fin de contiene().

    public void eliminar (T elemento) { // Borra un elemento de la coleccion.
        elementos.remove(elemento); // La comparacion utiliza equals().
    } // Fin de eliminar().

    public boolean estaVacio() { // Informa si no hay elementos.
        return elementos.isEmpty(); // Devuelve true si la lista esta vacia.
    } // Fin de estaVacio().

    @Override // Indica que se implementa el metodo requerido por Iterable.
    public Iterator<T> iterator() { // Permite usar este inventario en un for-each.
        return elementos.iterator(); // Devuelve el iterador de la lista interna.
    } // Fin de iterator().
} // Fin de Inventario<T>.
