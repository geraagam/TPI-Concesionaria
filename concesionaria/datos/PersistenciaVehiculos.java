package concesionaria.datos; // Capa de datos: lectura y escritura del archivo.

import java.io.File; // Representa el archivo en disco.
import java.io.FileInputStream; // Lee bytes del archivo.
import java.io.FileOutputStream; // Escribe bytes en el archivo.
import java.io.IOException; // Error de lectura o escritura.
import java.io.ObjectInputStream; // Reconstruye objetos guardados.
import java.io.ObjectOutputStream; // Guarda objetos completos.

import concesionaria.modelo.Inventario; // Lo que se guarda y se carga.
import concesionaria.modelo.Vehiculo; // Tipo de los elementos.

/**
 * Capa de datos: lee y guarda el inventario en el archivo {@code vehiculos.dat}
 * mediante serialización de Java. Aísla el trabajo con archivos del resto del programa.
 */
public class PersistenciaVehiculos {

    private static final String ARCHIVO = "vehiculos.dat"; // Relativo a la carpeta de ejecución.

    /**
     * Recupera el inventario guardado.
     *
     * @return el inventario del archivo, o uno vacío si todavía no existe el archivo
     * @throws IOException            si el archivo no se puede leer o no tiene un inventario válido
     * @throws ClassNotFoundException si el archivo contiene una clase que el programa no conoce
     */
    public static Inventario<Vehiculo> cargar() throws IOException, ClassNotFoundException {
        File archivo = new File(ARCHIVO);
        if (!archivo.exists()) { // Primera ejecución.
            return new Inventario<>();
        }

        try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(archivo))) { // Se cierra solo.
            Object objeto = entrada.readObject();
            if (!(objeto instanceof Inventario<?>)) { // Verifica que sea un inventario.
                throw new IOException("El archivo no contiene un inventario válido");
            }
            @SuppressWarnings("unchecked") // El genérico no se puede verificar en ejecución.
            Inventario<Vehiculo> inventario = (Inventario<Vehiculo>) objeto;
            return inventario;
        }
    }

    /**
     * Guarda el inventario completo, reemplazando el contenido anterior del archivo.
     *
     * @param inventario inventario a guardar
     * @throws IOException si no se puede escribir el archivo
     */
    public static void guardar(Inventario<Vehiculo> inventario) throws IOException {
        try (ObjectOutputStream salida = new ObjectOutputStream(new FileOutputStream(ARCHIVO))) {
            salida.writeObject(inventario);
        }
    }
}
