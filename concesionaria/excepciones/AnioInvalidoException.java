package concesionaria.excepciones; // Excepciones propias del dominio.

/**
 * Se lanza cuando el año de un vehículo está fuera del rango permitido.
 * Es una excepción verificada: quien crea un vehículo debe tratarla.
 */
public class AnioInvalidoException extends Exception { // Exception: el compilador obliga a tratarla.

    private static final long serialVersionUID = 1L;

    /**
     * Crea la excepción con un mensaje.
     *
     * @param mensaje explicación del problema, pensada para mostrarse al usuario
     */
    public AnioInvalidoException(String mensaje) {
        super(mensaje);
    }
}
