package concesionaria.negocio; // Capa de negocio: reglas del stock.

import java.io.IOException; // Error al guardar.
import java.util.ArrayList; // Lista para los resultados.
import java.util.List; // Interfaz de lista.
import java.util.Locale; // Mayúsculas sin depender del idioma de la PC.

import concesionaria.datos.PersistenciaVehiculos; // Capa de datos.
import concesionaria.excepciones.AnioInvalidoException; // Año inválido.
import concesionaria.excepciones.DatoInvalidoException; // Dato inválido.
import concesionaria.excepciones.VehiculoDuplicadoException; // Patente repetida.
import concesionaria.excepciones.VehiculoNoEncontradoException; // Patente inexistente.
import concesionaria.modelo.Auto; // Alta de autos.
import concesionaria.modelo.Camioneta; // Alta de camionetas.
import concesionaria.modelo.Condicion; // Nuevo o usado.
import concesionaria.modelo.Inventario; // Contenedor de vehículos.
import concesionaria.modelo.Moto; // Alta de motos.
import concesionaria.modelo.TipoCarroceria; // Carrocerías.
import concesionaria.modelo.TipoMoto; // Estilos de moto.
import concesionaria.modelo.Vehiculo; // Clase abstracta padre.

/**
 * Capa de negocio: aplica las reglas de la concesionaria (patente única, alta,
 * baja, búsquedas y resúmenes) y pide a la capa de datos que guarde los cambios.
 * No imprime ni lee nada: eso es responsabilidad de la consola.
 */
public class ConcesionariaService {

    private final Inventario<Vehiculo> inventario; // Stock sobre el que se trabaja.

    /**
     * Crea el servicio.
     *
     * @param inventario inventario ya cargado sobre el que trabajará el servicio
     */
    public ConcesionariaService(Inventario<Vehiculo> inventario) {
        this.inventario = inventario;
    }

    /**
     * Da de alta un auto y guarda el inventario.
     *
     * @param patente   patente única
     * @param marca     marca
     * @param modelo    modelo
     * @param anio      año de fabricación
     * @param color     color
     * @param km        kilometraje (0 si es nuevo)
     * @param precio    valor comercial en pesos
     * @param condicion nuevo o usado
     * @param carroceria tipo de carrocería
     * @throws AnioInvalidoException      si el año es inválido
     * @throws DatoInvalidoException      si otro dato es inválido
     * @throws VehiculoDuplicadoException si la patente ya existe
     * @throws IOException                si falla el guardado en archivo
     */
    public void agregarAuto(String patente, String marca, String modelo, int anio, String color,
                            int km, double precio, Condicion condicion, TipoCarroceria carroceria)
            throws AnioInvalidoException, DatoInvalidoException, VehiculoDuplicadoException, IOException {
        agregarYGuardar(new Auto(patente, marca, modelo, anio, color, km, precio, condicion, carroceria));
    }

    /** Da de alta una camioneta y guarda. */
    public void agregarCamioneta(String patente, String marca, String modelo, int anio, String color,
                                 int km, double precio, Condicion condicion, TipoCarroceria carroceria)
            throws AnioInvalidoException, DatoInvalidoException, VehiculoDuplicadoException, IOException {
        agregarYGuardar(new Camioneta(patente, marca, modelo, anio, color, km, precio, condicion, carroceria));
    }

    /** Da de alta una moto y guarda. */
    public void agregarMoto(String patente, String marca, String modelo, int anio, String color,
                            int km, double precio, Condicion condicion, TipoMoto tipo)
            throws AnioInvalidoException, DatoInvalidoException, VehiculoDuplicadoException, IOException {
        agregarYGuardar(new Moto(patente, marca, modelo, anio, color, km, precio, condicion, tipo));
    }

    /** Regla común de alta para los tres tipos: la patente no puede repetirse. */
    private void agregarYGuardar(Vehiculo vehiculo) throws VehiculoDuplicadoException, IOException {
        if (inventario.contiene(vehiculo)) { // equals compara por patente.
            throw new VehiculoDuplicadoException("Ya existe un vehículo con la patente " + vehiculo.getPatente());
        }
        inventario.agregar(vehiculo);
        PersistenciaVehiculos.guardar(inventario);
    }

    /**
     * Elimina un vehículo por patente (sin distinguir mayúsculas) y guarda el inventario.
     *
     * @param patente patente del vehículo a dar de baja
     * @throws VehiculoNoEncontradoException si no existe esa patente
     * @throws IOException                   si falla el guardado en archivo
     */
    public void eliminarPorPatente(String patente) throws VehiculoNoEncontradoException, IOException {
        String buscada;
        if (patente == null) {
            buscada = "";
        } else {
            buscada = patente.trim();
        }
        Vehiculo encontrado = null;

        for (Vehiculo vehiculo : inventario) {
            if (vehiculo.getPatente().equalsIgnoreCase(buscada)) {
                encontrado = vehiculo;
                break; // Ya lo encontró: corta el recorrido.
            }
        }

        if (encontrado == null) {
            throw new VehiculoNoEncontradoException("No se encontró un vehículo con la patente " + buscada.toUpperCase(Locale.ROOT));
        }
        inventario.eliminar(encontrado);
        PersistenciaVehiculos.guardar(inventario);
    }

    /**
     * Indica si el inventario no tiene vehículos.
     *
     * @return {@code true} si no hay vehículos cargados
     */
    public boolean estaVacio() {
        return inventario.estaVacio();
    }

    /**
     * Cuenta los vehículos cargados.
     *
     * @return cantidad de vehículos cargados
     */
    public int cantidad() {
        return inventario.tamanio();
    }

    /**
     * Entrega todos los vehículos para recorrerlos.
     *
     * @return vista recorrible, de solo lectura, con todos los vehículos
     */
    public Iterable<Vehiculo> listar() {
        return inventario; // Inventario implementa Iterable.
    }

    /**
     * Busca vehículos por marca, sin distinguir mayúsculas.
     *
     * @param marca marca a buscar
     * @return lista con las coincidencias (vacía si no hay ninguna)
     */
    public List<Vehiculo> buscarPorMarca(String marca) {
        List<Vehiculo> encontrados = new ArrayList<>();
        for (Vehiculo vehiculo : inventario) {
            if (vehiculo.getMarca().equalsIgnoreCase(marca.trim())) {
                encontrados.add(vehiculo);
            }
        }
        return encontrados;
    }

    /**
     * Suma el valor comercial de todo el stock.
     *
     * @return suma de los precios de todos los vehículos en stock
     */
    public double valorTotalStock() {
        double total = 0;
        for (Vehiculo vehiculo : inventario) {
            total += vehiculo.getPrecio();
        }
        return total;
    }

    /**
     * Guarda el inventario en archivo. La consola lo invoca al salir.
     *
     * @throws IOException si falla el guardado en archivo
     */
    public void guardar() throws IOException {
        PersistenciaVehiculos.guardar(inventario);
    }
}
