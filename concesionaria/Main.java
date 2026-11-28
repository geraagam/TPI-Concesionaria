package concesionaria;

import java.io.IOException;

import concesionaria.datos.PersistenciaVehiculos;
import concesionaria.modelo.Inventario;
import concesionaria.modelo.Vehiculo;
import concesionaria.negocio.ConcesionariaService;
import concesionaria.presentacion.ConsolaConcesionaria;

public class Main {

    public static void main(String[] args) {
        try {
            Inventario<Vehiculo> inventario = PersistenciaVehiculos.cargar();
            ConcesionariaService servicio = new ConcesionariaService(inventario);
            ConsolaConcesionaria consola = new ConsolaConcesionaria(servicio);
            consola.iniciar();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("No se pudo cargar el inventario: " + e.getMessage());
        }
    }
}
