package concesionaria.modelo; // Paquete del modelo.

import java.io.Serializable; // Permite guardar el objeto en un archivo.
import java.time.Year; // Para obtener el año actual.
import java.util.Locale; // Formato argentino y mayúsculas sin depender de la PC.
import java.util.Objects; // Comparaciones seguras con null.

import concesionaria.excepciones.AnioInvalidoException; // Año fuera de rango.
import concesionaria.excepciones.DatoInvalidoException; // Dato que incumple una regla.

/**
 * Clase abstracta que concentra los datos comunes de todo vehículo.
 * <p>
 * Es un JavaBean (atributos privados, constructor vacío, getters y setters) y
 * es serializable para poder guardarse en archivo. La identidad de un vehículo
 * es su patente: dos vehículos con la misma patente son "iguales".
 * Las reglas de validación viven aquí, en el modelo, y no en la consola.
 */
public abstract class Vehiculo implements Mostrable, Serializable { // abstract: no se puede hacer new Vehiculo().

    private static final long serialVersionUID = 2L; // Versión de la clase guardada.
    private static final int ANIO_MINIMO = 1900; // El año más viejo aceptado.
    private static final Locale LOCALE_AR = Locale.forLanguageTag("es-AR"); // Punto para miles, coma para decimales.

    private String patente; // Identificador único.
    private String marca; // Ford, Toyota...
    private String modelo; // Fiesta, Hilux...
    private Integer anio; // Wrapper de int.
    private String color; // Color.
    private Integer km; // Wrapper de int.
    private Double precio; // Wrapper de double: valor en pesos.
    private Condicion condicion; // Nuevo o usado.

    /** Constructor vacío exigido por la convención JavaBean. */
    public Vehiculo() {
    }

    /**
     * Crea un vehículo validando todos sus datos.
     *
     * @param patente   identificador único; se guarda sin espacios y en mayúsculas
     * @param marca     marca, no vacía
     * @param modelo    modelo, no vacío
     * @param anio      año entre 1900 y el año próximo
     * @param color     color, no vacío
     * @param km        kilometraje, mayor o igual a 0 (debe ser 0 si es nuevo)
     * @param precio    valor comercial, mayor a 0
     * @param condicion nuevo o usado
     * @throws AnioInvalidoException si el año está fuera de rango
     * @throws DatoInvalidoException si algún otro dato incumple las reglas
     */
    public Vehiculo(String patente, String marca, String modelo, Integer anio, String color,
                    Integer km, Double precio, Condicion condicion)
            throws AnioInvalidoException, DatoInvalidoException {
        this.patente = validarTexto(patente, "patente").toUpperCase(Locale.ROOT); // Se guarda en mayúsculas.
        this.marca = validarTexto(marca, "marca");
        this.modelo = validarTexto(modelo, "modelo");
        this.anio = validarAnio(anio);
        this.color = validarTexto(color, "color");
        this.condicion = requerir(condicion, "condición");
        this.km = validarKm(km);
        validarCoherencia(this.condicion, this.km); // Regla cruzada: un 0 km no puede tener km.
        this.precio = validarPrecio(precio);
    }

    // ---------------------------------------------------------------- validaciones

    private static String validarTexto(String valor, String campo) throws DatoInvalidoException {
        if (valor == null || valor.trim().isEmpty()) { // "   " también cuenta como vacío.
            throw new DatoInvalidoException("El campo " + campo + " no puede estar vacío");
        }
        return valor.trim();
    }

    private static Integer validarAnio(Integer anio) throws AnioInvalidoException {
        int maximo = Year.now().getValue() + 1; // Se admite el modelo del año próximo.
        if (anio == null || anio < ANIO_MINIMO || anio > maximo) {
            throw new AnioInvalidoException("El año " + anio + " no es válido (debe estar entre "
                    + ANIO_MINIMO + " y " + maximo + ")");
        }
        return anio;
    }

    private static Integer validarKm(Integer km) throws DatoInvalidoException {
        if (km == null || km < 0) {
            throw new DatoInvalidoException("El kilometraje no puede ser negativo");
        }
        return km;
    }

    private static Double validarPrecio(Double precio) throws DatoInvalidoException {
        if (precio == null || precio <= 0) {
            throw new DatoInvalidoException("El precio debe ser mayor a cero");
        }
        return precio;
    }

    private static void validarCoherencia(Condicion condicion, Integer km) throws DatoInvalidoException {
        if (condicion == Condicion.NUEVO && km != null && km > 0) {
            throw new DatoInvalidoException("Un vehículo nuevo (0 km) no puede tener kilometraje");
        }
    }

    /**
     * Método genérico que rechaza valores nulos. Lo usan también las subclases
     * para validar su dato propio (carrocería o tipo de moto).
     *
     * @param valor valor a controlar
     * @param campo nombre del campo, para el mensaje de error
     * @param <T>   tipo del valor
     * @return el mismo valor, si no es nulo
     * @throws DatoInvalidoException si el valor es nulo
     */
    protected static <T> T requerir(T valor, String campo) throws DatoInvalidoException { // <T>: funciona con cualquier tipo.
        if (valor == null) {
            throw new DatoInvalidoException("Falta indicar: " + campo);
        }
        return valor;
    }

    /**
     * Da formato de pesos argentinos a un importe, por ejemplo {@code $12.500.000,00}.
     *
     * @param valor importe a formatear; si es nulo devuelve "s/d"
     * @return texto con el importe formateado
     */
    public static String formatearPesos(Double valor) {
        if (valor == null) {
            return "s/d";
        } else {
            return String.format(LOCALE_AR, "$%,.2f", valor);
        }
    }

    // ---------------------------------------------------------------- getters y setters

    /**
     * Devuelve la patente.
     *
     * @return patente (en mayúsculas); no tiene setter porque es la clave del vehículo
     */
    public String getPatente() {
        return patente;
    }

    /**
     * Devuelve la marca.
     *
     * @return marca del vehículo
     */
    public String getMarca() {
        return marca;
    }

    /**
     * Establece la marca.
     *
     * @param marca nueva marca, no vacía
     * @throws DatoInvalidoException si la marca está vacía
     */
    public void setMarca(String marca) throws DatoInvalidoException {
        this.marca = validarTexto(marca, "marca");
    }

    /**
     * Devuelve el modelo.
     *
     * @return modelo del vehículo
     */
    public String getModelo() {
        return modelo;
    }

    /**
     * Establece el modelo.
     *
     * @param modelo nuevo modelo, no vacío
     * @throws DatoInvalidoException si el modelo está vacío
     */
    public void setModelo(String modelo) throws DatoInvalidoException {
        this.modelo = validarTexto(modelo, "modelo");
    }

    /**
     * Devuelve el año.
     *
     * @return año de fabricación
     */
    public Integer getAnio() {
        return anio;
    }

    /**
     * Establece el año.
     *
     * @param anio nuevo año, dentro del rango permitido
     * @throws AnioInvalidoException si el año está fuera de rango
     */
    public void setAnio(Integer anio) throws AnioInvalidoException {
        this.anio = validarAnio(anio);
    }

    /**
     * Devuelve el color.
     *
     * @return color del vehículo
     */
    public String getColor() {
        return color;
    }

    /**
     * Establece el color.
     *
     * @param color nuevo color, no vacío
     * @throws DatoInvalidoException si el color está vacío
     */
    public void setColor(String color) throws DatoInvalidoException {
        this.color = validarTexto(color, "color");
    }

    /**
     * Devuelve el kilometraje.
     *
     * @return kilometraje recorrido
     */
    public Integer getKm() {
        return km;
    }

    /**
     * Establece el kilometraje.
     *
     * @param km nuevo kilometraje, mayor o igual a 0
     * @throws DatoInvalidoException si es negativo o si el vehículo es nuevo y km &gt; 0
     */
    public void setKm(Integer km) throws DatoInvalidoException {
        validarKm(km);
        validarCoherencia(condicion, km);
        this.km = km;
    }

    /**
     * Devuelve el precio.
     *
     * @return valor comercial en pesos
     */
    public Double getPrecio() {
        return precio;
    }

    /**
     * Establece el precio.
     *
     * @param precio nuevo valor comercial, mayor a cero
     * @throws DatoInvalidoException si es nulo o menor o igual a cero
     */
    public void setPrecio(Double precio) throws DatoInvalidoException {
        this.precio = validarPrecio(precio);
    }

    /**
     * Devuelve la condición.
     *
     * @return condición comercial (nuevo o usado)
     */
    public Condicion getCondicion() {
        return condicion;
    }

    /**
     * Establece la condición.
     *
     * @param condicion nueva condición
     * @throws DatoInvalidoException si es nula o si pasa a nuevo teniendo kilometraje
     */
    public void setCondicion(Condicion condicion) throws DatoInvalidoException {
        requerir(condicion, "condición");
        validarCoherencia(condicion, km);
        this.condicion = condicion;
    }

    // ---------------------------------------------------------------- Object

    /**
     * Arma un resumen legible del vehículo.
     *
     * @return resumen en una línea con los datos comunes del vehículo
     */
    @Override
    public String toString() {
        return patente + " - " + marca + " " + modelo + " " + anio + " - " + color
                + " - " + km + " km - " + formatearPesos(precio) + " - " + condicion;
    }

    /**
     * Dos vehículos son iguales si tienen la misma patente.
     *
     * @param obj objeto a comparar
     * @return {@code true} si es un vehículo con la misma patente
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Vehiculo)) { // También da false si obj es null.
            return false;
        }
        return Objects.equals(patente, ((Vehiculo) obj).patente);
    }

    /**
     * Calcula el código hash a partir de la patente.
     *
     * @return código hash calculado con la misma patente que usa {@link #equals(Object)}
     */
    @Override
    public int hashCode() {
        return Objects.hashCode(patente);
    }
}
