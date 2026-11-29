package concesionaria; // Paquete raíz.

import java.io.IOException; // Error al leer el archivo.

import concesionaria.datos.PersistenciaVehiculos; // Capa de datos.
import concesionaria.modelo.Inventario; // Contenedor de vehículos.
import concesionaria.modelo.Vehiculo; // Tipo de los elementos.
import concesionaria.negocio.ConcesionariaService; // Capa de negocio.
import concesionaria.presentacion.ConsolaConcesionaria; // Capa de presentación.

/**
 * Punto de entrada: carga el inventario guardado y conecta las tres capas
 * (datos, negocio y presentación). No contiene lógica propia.
 */
public class Main {

    /**
     * Inicia la aplicación.
     *
     * @param args no se usan
     */
    public static void main(String[] args) {
        try {
            Inventario<Vehiculo> inventario = PersistenciaVehiculos.cargar(); // Lee vehiculos.dat o crea uno vacío.
            ConcesionariaService servicio = new ConcesionariaService(inventario);
            new ConsolaConcesionaria(servicio).iniciar();
        } catch (IOException | ClassNotFoundException e) { // El archivo no se pudo leer o es de otra versión.
            System.out.println("No se pudo cargar el inventario: " + e.getMessage());
            System.out.println("Si vehiculos.dat es de una versión anterior, borralo y volvé a iniciar.");
        }
    }
}
