package concesionaria.excepciones;

public class VehiculoDuplicadoException extends Exception { // Error propio para impedir duplicados.

    public VehiculoDuplicadoException(String mensaje) { // Recibe el mensaje que se mostrara al usuario.
        super(mensaje); // Entrega el mensaje a la clase Exception de Java.
    } // Fin del constructor.
} // Fin de la excepcion.
