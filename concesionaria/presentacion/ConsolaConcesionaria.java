package concesionaria.presentacion;

import java.io.IOException;
import java.util.Scanner;

import concesionaria.excepciones.AnioInvalidoException;
import concesionaria.excepciones.VehiculoDuplicadoException;
import concesionaria.excepciones.VehiculoNoEncontradoException;
import concesionaria.modelo.Auto;
import concesionaria.modelo.Camioneta;
import concesionaria.modelo.Condicion;
import concesionaria.modelo.Moto;
import concesionaria.modelo.TipoCarroceria;
import concesionaria.modelo.TipoMoto;
import concesionaria.modelo.Vehiculo;
import concesionaria.negocio.ConcesionariaService;

/**
 * Capa de presentacion: muestra el menu y lee lo que ingresa el usuario.
 */
public class ConsolaConcesionaria {

    private final ConcesionariaService servicio;

    public ConsolaConcesionaria(ConcesionariaService servicio) {
        this.servicio = servicio;
    }

    public void iniciar() {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Vehículos cargados: " + servicio.cantidad());
            int opcion = -1;

            while (opcion != 0) {
                mostrarMenu();

                try {
                    opcion = Integer.parseInt(sc.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Tenés que ingresar un número");
                    continue;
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
                    case 0:
                        guardarAlSalir();
                        System.out.println("Chau!");
                        break;
                    default:
                        System.out.println("Opción inválida");
                }
            }
        }
    }

    private void mostrarMenu() {
        System.out.println("\n--- CONCESIONARIA ---");
        System.out.println("1. Agregar vehículo");
        System.out.println("2. Listar vehículos");
        System.out.println("3. Buscar por marca");
        System.out.println("4. Eliminar vehículo");
        System.out.println("0. Salir");
        System.out.print("Opción: ");
    }

    private void agregarVehiculo(Scanner sc) {
        try {
            System.out.println("1. Auto  2. Camioneta  3. Moto");
            int tipo = Integer.parseInt(sc.nextLine());

            System.out.print("Patente: ");
            String patente = sc.nextLine();
            System.out.print("Marca: ");
            String marca = sc.nextLine();
            System.out.print("Modelo: ");
            String modelo = sc.nextLine();
            System.out.print("Año: ");
            int anio = Integer.parseInt(sc.nextLine());
            System.out.print("Color: ");
            String color = sc.nextLine();
            Condicion condicion = elegirCondicion(sc);

            int km = 0;
            if (condicion == Condicion.USADO) {
                System.out.print("Kilometraje: ");
                km = Integer.parseInt(sc.nextLine());
            }

            if (tipo == 1) {
                TipoCarroceria carroceria = elegirOpcion(
                        sc, TipoCarroceria.values(), "Carrocería");
                servicio.agregarAuto(patente, marca, modelo, anio, color, km,
                        condicion, carroceria);
            } else if (tipo == 2) {
                TipoCarroceria carroceria = elegirOpcion(
                        sc, TipoCarroceria.values(), "Carrocería");
                servicio.agregarCamioneta(patente, marca, modelo, anio, color, km,
                        condicion, carroceria);
            } else if (tipo == 3) {
                TipoMoto tipoMoto = elegirOpcion(sc, TipoMoto.values(), "Tipo de moto");
                servicio.agregarMoto(patente, marca, modelo, anio, color, km,
                        condicion, tipoMoto);
            } else {
                System.out.println("Tipo de vehículo inválido");
                return;
            }

            System.out.println("Vehículo agregado y guardado");
        } catch (NumberFormatException e) {
            System.out.println("Error: ingresaste un dato que no es número");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (AnioInvalidoException | VehiculoDuplicadoException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Vehículo agregado, pero no se pudo guardar: "
                    + e.getMessage());
        }
    }

    private Condicion elegirCondicion(Scanner sc) {
        return elegirOpcion(sc, Condicion.values(), "Condición (1. Nuevo, 2. Usado)");
    }

    private <T> T elegirOpcion(Scanner sc, T[] opciones, String titulo) {
        System.out.println(titulo + ":");
        for (int i = 0; i < opciones.length; i++) {
            System.out.println((i + 1) + ". " + opciones[i]);
        }

        int numero = Integer.parseInt(sc.nextLine());
        if (numero < 1 || numero > opciones.length) {
            throw new IllegalArgumentException("La opción elegida no existe");
        }
        return opciones[numero - 1];
    }

    private void listarVehiculos() {
        if (servicio.estaVacio()) {
            System.out.println("No hay vehículos cargados");
            return;
        }

        for (Vehiculo vehiculo : servicio.listar()) {
            vehiculo.mostrarDetalle();
        }
    }

    private void buscarPorMarca(Scanner sc) {
        System.out.print("Marca a buscar: ");
        String marca = sc.nextLine();
        Iterable<Vehiculo> encontrados = servicio.buscarPorMarca(marca);

        boolean encontro = false;
        for (Vehiculo vehiculo : encontrados) {
            vehiculo.mostrarDetalle();
            encontro = true;
        }
        if (!encontro) {
            System.out.println("No se encontraron vehículos de esa marca");
        }
    }

    private void eliminarVehiculo(Scanner sc) {
        System.out.print("Ingrese la patente del vehículo a eliminar: ");
        String patente = sc.nextLine();

        try {
            servicio.eliminarPorPatente(patente);
            System.out.println("Vehículo eliminado y guardado");
        } catch (VehiculoNoEncontradoException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println("El vehículo se eliminó, pero no se pudo guardar: "
                    + e.getMessage());
        }
    }

    private void guardarAlSalir() {
        try {
            servicio.guardar();
        } catch (IOException e) {
            System.out.println("No se pudo guardar el inventario: " + e.getMessage());
        }
    }
}
