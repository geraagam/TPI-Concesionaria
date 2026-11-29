package concesionaria.modelo; // Paquete del modelo.

import java.io.Serializable; // Permite guardar el inventario en un archivo.
import java.util.ArrayList; // Lista dinámica donde se guardan los elementos.
import java.util.Collections; // Para devolver una vista de solo lectura.
import java.util.Iterator; // Permite recorrer los elementos.

/**
 * Contenedor genérico de elementos, basado en una lista.
 * <p>
 * Es genérico: el tipo de elemento se define al usarlo. En este programa se usa
 * como {@code Inventario<Vehiculo>}, y el compilador impide agregar otra cosa.
 *
 * @param <T> tipo de los elementos que guarda
 */
public class Inventario<T> implements Iterable<T>, Serializable { // <T>: el tipo se define al usarla.

    private static final long serialVersionUID = 2L; // Versión de la estructura guardada.

    private final ArrayList<T> elementos = new ArrayList<>(); // Lista interna con los elementos.

    /**
     * Agrega un elemento al final de la lista.
     *
     * @param elemento elemento a guardar
     */
    public void agregar(T elemento) {
        elementos.add(elemento);
    }

    /**
     * Indica si el elemento ya está en la lista.
     *
     * @param elemento elemento a buscar
     * @return {@code true} si hay un elemento igual (según su {@code equals})
     */
    public boolean contiene(T elemento) {
        return elementos.contains(elemento); // En Vehiculo, equals compara por patente.
    }

    /**
     * Elimina un elemento de la lista.
     *
     * @param elemento elemento a quitar
     * @return {@code true} si lo encontró y lo eliminó
     */
    public boolean eliminar(T elemento) {
        return elementos.remove(elemento);
    }

    /**
     * Indica si el inventario no tiene elementos.
     *
     * @return {@code true} si no hay elementos
     */
    public boolean estaVacio() {
        return elementos.isEmpty();
    }

    /**
     * Cuenta los elementos guardados.
     *
     * @return cantidad de elementos guardados
     */
    public int tamanio() {
        return elementos.size();
    }

    /**
     * Permite recorrer el inventario con for-each, sin permitir borrar desde afuera.
     *
     * @return iterador de solo lectura sobre los elementos
     */
    @Override
    public Iterator<T> iterator() { // Hace posible escribir: for (Vehiculo v : inventario).
        return Collections.unmodifiableList(elementos).iterator(); // Vista de solo lectura.
    }
}
