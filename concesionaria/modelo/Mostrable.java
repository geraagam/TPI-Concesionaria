package concesionaria.modelo; // Paquete del modelo.

/**
 * Contrato para los objetos que saben describirse a sí mismos en texto.
 * La descripción se devuelve (no se imprime) para que la capa de presentación
 * decida cómo mostrarla.
 */
public interface Mostrable { // Una interfaz define QUÉ se hace, no CÓMO.

    /**
     * Arma la descripción del objeto.
     *
     * @return descripción completa del objeto, lista para mostrar al usuario
     */
    String mostrarDetalle(); // Sin cuerpo: cada clase que la implemente debe escribirlo.
}
