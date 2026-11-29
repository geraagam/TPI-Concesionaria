package concesionaria.excepciones; // Excepciones propias del dominio.

/**
 * Se lanza cuando se busca o elimina una patente que no está en el inventario.
 */
public class VehiculoNoEncontradoException extends Exception { // Exception: el compilador obliga a tratarla.

    private static final long serialVersionUID = 1L;

    /**
     * Crea la excepción con un mensaje.
     *
     * @param mensaje explicación del problema, pensada para mostrarse al usuario
     */
    public VehiculoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
