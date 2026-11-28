package concesionaria.negocio;

import java.io.IOException;
import java.util.ArrayList;

import concesionaria.datos.PersistenciaVehiculos;
import concesionaria.excepciones.AnioInvalidoException;
import concesionaria.excepciones.VehiculoDuplicadoException;
import concesionaria.excepciones.VehiculoNoEncontradoException;
import concesionaria.modelo.Auto;
import concesionaria.modelo.Camioneta;
import concesionaria.modelo.Condicion;
import concesionaria.modelo.Inventario;
import concesionaria.modelo.Moto;
import concesionaria.modelo.TipoCarroceria;
import concesionaria.modelo.TipoMoto;
import concesionaria.modelo.Vehiculo;

/**
 * Capa de negocio: aplica las reglas de la concesionaria.
 */
public class ConcesionariaService {

    private final Inventario<Vehiculo> inventario;

    public ConcesionariaService(Inventario<Vehiculo> inventario) {
        this.inventario = inventario;
    }

    public void agregarAuto(String patente, String marca, String modelo, int anio,
                            String color, int km, Condicion condicion,
                            TipoCarroceria carroceria)
            throws AnioInvalidoException, VehiculoDuplicadoException, IOException {
        agregarYGuardar(new Auto(patente, marca, modelo, anio, color, km,
                condicion, carroceria));
    }

    public void agregarCamioneta(String patente, String marca, String modelo, int anio,
                                 String color, int km, Condicion condicion,
                                 TipoCarroceria carroceria)
            throws AnioInvalidoException, VehiculoDuplicadoException, IOException {
        agregarYGuardar(new Camioneta(patente, marca, modelo, anio, color, km,
                condicion, carroceria));
    }

    public void agregarMoto(String patente, String marca, String modelo, int anio,
                            String color, int km, Condicion condicion, TipoMoto tipo)
            throws AnioInvalidoException, VehiculoDuplicadoException, IOException {
        agregarYGuardar(new Moto(patente, marca, modelo, anio, color, km,
                condicion, tipo));
    }

    private void agregarYGuardar(Vehiculo vehiculo)
            throws VehiculoDuplicadoException, IOException {
        if (vehiculo.getPatente() == null || vehiculo.getPatente().trim().isEmpty()) {
            throw new IllegalArgumentException("La patente no puede estar vacía");
        }
        if (tienePatente(vehiculo.getPatente())) {
            throw new VehiculoDuplicadoException("Ya existe un vehículo con esa patente");
        }

        inventario.agregar(vehiculo);
        PersistenciaVehiculos.guardar(inventario);
    }

    private boolean tienePatente(String patente) {
        for (Vehiculo vehiculo : inventario) {
            if (vehiculo.getPatente() != null
                    && vehiculo.getPatente().equalsIgnoreCase(patente)) {
                return true;
            }
        }
        return false;
    }

    public void eliminarPorPatente(String patente)
            throws VehiculoNoEncontradoException, IOException {
        Vehiculo encontrado = null;

        for (Vehiculo vehiculo : inventario) {
            if (vehiculo.getPatente() != null
                    && vehiculo.getPatente().equalsIgnoreCase(patente)) {
                encontrado = vehiculo;
                break;
            }
        }

        if (encontrado == null) {
            throw new VehiculoNoEncontradoException(
                    "No se encontró un vehículo con la patente " + patente);
        }

        inventario.eliminar(encontrado);
        PersistenciaVehiculos.guardar(inventario);
    }

    public boolean estaVacio() {
        return inventario.estaVacio();
    }

    public int cantidad() {
        int cantidad = 0;
        for (Vehiculo vehiculo : inventario) {
            cantidad++;
        }
        return cantidad;
    }

    public Iterable<Vehiculo> listar() {
        return inventario;
    }

    public ArrayList<Vehiculo> buscarPorMarca(String marca) {
        ArrayList<Vehiculo> encontrados = new ArrayList<>();
        for (Vehiculo vehiculo : inventario) {
            if (vehiculo.getMarca().equalsIgnoreCase(marca)) {
                encontrados.add(vehiculo);
            }
        }
        return encontrados;
    }

    public void guardar() throws IOException {
        PersistenciaVehiculos.guardar(inventario);
    }
}
