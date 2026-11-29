package concesionaria.excepciones; // Excepciones propias del dominio.

/**
 * Se lanza cuando se intenta agregar un vehículo con una patente que ya existe.
 */
public class VehiculoDuplicadoException extends Exception { // Exception: el compilador obliga a tratarla.

    private static final long serialVersionUID = 1L;

    /**
     * Crea la excepción con un mensaje.
     *
     * @param mensaje explicación del problema, pensada para mostrarse al usuario
     */
    public VehiculoDuplicadoException(String mensaje) {
        super(mensaje);
    }
}
