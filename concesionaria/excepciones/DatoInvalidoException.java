package concesionaria.excepciones; // Excepciones propias del dominio.

/**
 * Se lanza cuando un dato de un vehículo no cumple las reglas del dominio:
 * texto vacío, kilometraje negativo, precio menor o igual a cero, valor nulo
 * o un vehículo nuevo con kilometraje distinto de cero.
 */
public class DatoInvalidoException extends Exception { // Exception: el compilador obliga a tratarla.

    private static final long serialVersionUID = 1L;

    /**
     * Crea la excepción con un mensaje.
     *
     * @param mensaje explicación del problema, pensada para mostrarse al usuario
     */
    public DatoInvalidoException(String mensaje) {
        super(mensaje);
    }
}
