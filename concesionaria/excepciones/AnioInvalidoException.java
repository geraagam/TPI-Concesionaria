package concesionaria.excepciones;

public class AnioInvalidoException extends Exception { // Error propio para anios fuera del rango permitido.

    public AnioInvalidoException(String mensaje) { // Recibe la explicacion del problema.
        super(mensaje); // Guarda el mensaje en la clase Exception de Java.
    } // Fin del constructor.
} // Fin de la excepcion.
