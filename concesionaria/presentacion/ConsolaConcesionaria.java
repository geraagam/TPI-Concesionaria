package concesionaria.presentacion; // Capa de presentación: menú y lectura por teclado.

import java.io.IOException; // Error al guardar.
import java.util.List; // Lista de resultados.
import java.util.NoSuchElementException; // Se cerró la entrada del teclado.
import java.util.Scanner; // Lee lo que escribe el usuario.

import concesionaria.excepciones.AnioInvalidoException; // Año inválido.
import concesionaria.excepciones.DatoInvalidoException; // Dato inválido.
import concesionaria.excepciones.VehiculoDuplicadoException; // Patente repetida.
import concesionaria.excepciones.VehiculoNoEncontradoException; // Patente inexistente.
import concesionaria.modelo.Condicion; // Nuevo o usado.
import concesionaria.modelo.TipoCarroceria; // Carrocerías.
import concesionaria.modelo.TipoMoto; // Estilos de moto.
import concesionaria.modelo.TipoVehiculo; // Tipos de vehículo.
import concesionaria.modelo.Vehiculo; // Para mostrar vehículos.
import concesionaria.negocio.ConcesionariaService; // Capa de negocio.

/**
 * Capa de presentación: muestra el menú, lee los datos con {@link Scanner} y
 * muestra los resultados y errores. No contiene reglas de negocio: todo se
 * delega en {@link ConcesionariaService}.
 */
public class ConsolaConcesionaria {

    private final ConcesionariaService servicio; // La consola solo conoce al servicio.

    /**
     * Crea la consola.
     *
     * @param servicio capa de negocio a la que la consola delega las operaciones
     */
    public ConsolaConcesionaria(ConcesionariaService servicio) {
        this.servicio = servicio;
    }

    /** Muestra el menú en bucle hasta que el usuario elige salir. */
    public void iniciar() {
        try (Scanner sc = new Scanner(System.in)) { // Se cierra solo.
            System.out.println("Vehículos cargados: " + servicio.cantidad());
            int opcion = -1;

            while (opcion != 0) {
                mostrarMenu();
                try {
                    opcion = Integer.parseInt(sc.nextLine().trim());
                } catch (NumberFormatException e) { // Escribió letras.
                    System.out.println("Tenés que ingresar un número");
                    continue; // Vuelve a mostrar el menú.
                }

                switch (opcion) {
                    case 1:
                        agregarVehiculo(sc);
                        break;
                    case 2:
                        listarVehiculos();
                        break;
                    case 3:
                        buscarPorMarca(sc);
                        break;
                    case 4:
                        eliminarVehiculo(sc);
                        break;
                    case 5:
                        mostrarValorTotal();
                        break;
                    case 0:
                        guardarAlSalir();
                        System.out.println("Chau!");
                        break;
                    default:
                        System.out.println("Opción inválida");
                }
            }
        } catch (NoSuchElementException e) { // Ctrl+D: se cerró la entrada.
            guardarAlSalir(); // Guarda igual para no perder datos.
            System.out.println("\nEntrada finalizada. Chau!");
        }
    }

    private void mostrarMenu() {
        System.out.println("\n--- CONCESIONARIA ---");
        System.out.println("1. Agregar vehículo");
        System.out.println("2. Listar vehículos");
        System.out.println("3. Buscar por marca");
        System.out.println("4. Eliminar vehículo");
        System.out.println("5. Valor total del stock");
        System.out.println("0. Salir");
        System.out.print("Opción: ");
    }

    // ------------------------------------------------------------ lectura de datos

    /** Pide un texto y repite la pregunta hasta que no sea vacío. */
    private String leerTexto(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = sc.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("El dato no puede estar vacío. Intentá de nuevo.");
        }
    }

    /** Pide un entero y repite la pregunta hasta que el usuario escriba un número válido. */
    private int leerEntero(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(sc.nextLine().trim()); // Wrapper Integer.parseInt.
            } catch (NumberFormatException e) {
                System.out.println("Ingresá un número entero válido. Intentá de nuevo.");
            }
        }
    }

    /** Pide un decimal (acepta coma o punto) y repite la pregunta hasta que sea válido. */
    private double leerDecimal(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Double.parseDouble(sc.nextLine().trim().replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Ingresá un número válido (ej: 15000000). Intentá de nuevo.");
            }
        }
    }

    /**
     * Método genérico: muestra las constantes de cualquier enum como opciones
     * numeradas y devuelve la elegida, repitiendo la pregunta si el número no existe.
     */
    private <E extends Enum<E>> E elegir(Scanner sc, String titulo, E[] opciones) { // Sirve para cualquier enum.
        System.out.println(titulo + ":");
        for (int i = 0; i < opciones.length; i++) {
            System.out.println((i + 1) + ". " + opciones[i]);
        }
        while (true) {
            int numero = leerEntero(sc, "Opción: ");
            if (numero >= 1 && numero <= opciones.length) {
                return opciones[numero - 1]; // El arreglo empieza en 0, por eso -1.
            }
            System.out.println("Elegí un número entre 1 y " + opciones.length);
        }
    }

    // ------------------------------------------------------------ opciones del menú

    /** Opción 1: recoge los datos y delega la validación y el alta al servicio. */
    private void agregarVehiculo(Scanner sc) {
        try {
            TipoVehiculo tipo = elegir(sc, "Tipo de vehículo", TipoVehiculo.values());
            String patente = leerTexto(sc, "Patente: ");
            String marca = leerTexto(sc, "Marca: ");
            String modelo = leerTexto(sc, "Modelo: ");
            int anio = leerEntero(sc, "Año: "); // Solo verifica que sea número; el rango lo valida el modelo.
            String color = leerTexto(sc, "Color: ");
            Condicion condicion = elegir(sc, "Condición", Condicion.values());

            int km = 0; // Un 0 km no pide kilometraje.
            if (condicion == Condicion.USADO) {
                km = leerEntero(sc, "Kilometraje: ");
            }
            double precio = leerDecimal(sc, "Precio ($): ");

            switch (tipo) {
                case AUTO:
                    servicio.agregarAuto(patente, marca, modelo, anio, color, km, precio, condicion,
                            elegir(sc, "Carrocería", TipoCarroceria.values()));
                    break;
                case CAMIONETA:
                    servicio.agregarCamioneta(patente, marca, modelo, anio, color, km, precio, condicion,
                            elegir(sc, "Carrocería", TipoCarroceria.values()));
                    break;
                case MOTO:
                    servicio.agregarMoto(patente, marca, modelo, anio, color, km, precio, condicion,
                            elegir(sc, "Tipo de moto", TipoMoto.values()));
                    break;
                default:
                    break;
            }
            System.out.println("Vehículo agregado y guardado");
        } catch (AnioInvalidoException | DatoInvalidoException | VehiculoDuplicadoException e) {
            System.out.println("Error: " + e.getMessage()); // Errores de reglas del negocio.
        } catch (IOException e) {
            System.out.println("Vehículo agregado, pero no se pudo guardar: " + e.getMessage());
        }
    }

    /** Opción 2: cada vehículo arma su detalle (polimorfismo) y la consola lo imprime. */
    private void listarVehiculos() {
        if (servicio.estaVacio()) {
            System.out.println("No hay vehículos cargados");
            return;
        }
        for (Vehiculo vehiculo : servicio.listar()) {
            System.out.println(vehiculo.mostrarDetalle()); // Polimorfismo: cada clase muestra lo suyo.
        }
    }

    /** Opción 3: pide una marca y muestra las coincidencias. */
    private void buscarPorMarca(Scanner sc) {
        String marca = leerTexto(sc, "Marca a buscar: ");
        List<Vehiculo> encontrados = servicio.buscarPorMarca(marca);

        if (encontrados.isEmpty()) {
            System.out.println("No se encontraron vehículos de esa marca");
            return;
        }
        for (Vehiculo vehiculo : encontrados) {
            System.out.println(vehiculo.mostrarDetalle());
        }
    }

    /** Opción 4: pide una patente y delega la baja al servicio. */
    private void eliminarVehiculo(Scanner sc) {
        String patente = leerTexto(sc, "Ingrese la patente del vehículo a eliminar: ");
        try {
            servicio.eliminarPorPatente(patente);
            System.out.println("Vehículo eliminado y guardado");
        } catch (VehiculoNoEncontradoException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println("El vehículo se eliminó, pero no se pudo guardar: " + e.getMessage());
        }
    }

    /** Opción 5: muestra el valor total del stock. */
    private void mostrarValorTotal() {
        if (servicio.estaVacio()) {
            System.out.println("No hay vehículos cargados");
            return;
        }
        System.out.println("Valor total del stock: " + Vehiculo.formatearPesos(servicio.valorTotalStock()));
    }

    /** Al elegir salir pide al servicio que guarde el inventario. */
    private void guardarAlSalir() {
        try {
            servicio.guardar();
        } catch (IOException e) {
            System.out.println("No se pudo guardar el inventario: " + e.getMessage());
        }
    }
}
