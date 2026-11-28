package concesionaria.datos;

import java.io.File; // Representa el archivo del inventario.
import java.io.FileInputStream; // Lee bytes desde el archivo.
import java.io.FileOutputStream; // Escribe bytes en el archivo.
import java.io.IOException; // Tipo de error para lectura y escritura.
import java.io.ObjectInputStream; // Reconstruye objetos guardados.
import java.io.ObjectOutputStream; // Guarda objetos completos.

import concesionaria.modelo.Inventario;
import concesionaria.modelo.Vehiculo;

/**
 * Lee y guarda el inventario en el archivo local vehiculos.dat.
 */
public class PersistenciaVehiculos { // Aisla el trabajo con archivos del menu y del servicio.

    private static final String ARCHIVO = "vehiculos.dat"; // Nombre relativo a la carpeta de ejecucion.

    public static Inventario<Vehiculo> cargar() // Recupera un inventario o crea uno vacio.
            throws IOException, ClassNotFoundException { // Informa fallos al codigo que llama.
        File archivo = new File(ARCHIVO); // Prepara la referencia al archivo.
        if (!archivo.exists()) { // La primera ejecucion aun no tiene datos guardados.
            return new Inventario<>(); // Devuelve una coleccion nueva y vacia.
        } // Fin de la comprobacion inicial.

        try (ObjectInputStream entrada = // Abre un lector de objetos que se cerrara automaticamente.
                     new ObjectInputStream(new FileInputStream(archivo))) { // Conecta el lector al archivo.
            Object objeto = entrada.readObject(); // Lee el objeto que se guardo anteriormente.
            if (!(objeto instanceof Inventario<?>)) { // Comprueba que el contenido tenga el tipo esperado.
                throw new IOException("El archivo no contiene un inventario válido"); // Informa formato incorrecto.
            } // Fin de la validacion del contenido.

            @SuppressWarnings("unchecked") // Java no puede verificar el tipo generico guardado en el archivo.
            Inventario<Vehiculo> inventario = (Inventario<Vehiculo>) objeto; // Convierte el objeto recuperado.
            return inventario; // Devuelve el inventario a Main.
        } // Cierra automaticamente el archivo y termina la carga.
    } // Fin de cargar().

    public static void guardar(Inventario<Vehiculo> inventario) throws IOException { // Guarda el inventario actual.
        try (ObjectOutputStream salida = // Abre un escritor de objetos que se cerrara automaticamente.
                     new ObjectOutputStream(new FileOutputStream(ARCHIVO))) { // Crea o reemplaza el archivo.
            salida.writeObject(inventario); // Serializa el inventario y los vehiculos que contiene.
        } // Cierra el archivo al terminar la escritura.
    } // Fin de guardar().
} // Fin de la clase de persistencia.
