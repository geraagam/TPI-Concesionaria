package concesionaria.modelo; // Paquete del modelo.

import concesionaria.excepciones.AnioInvalidoException; // Año fuera de rango.
import concesionaria.excepciones.DatoInvalidoException; // Dato que incumple una regla.

/**
 * Representa una camioneta. Hereda los datos comunes de {@link Vehiculo}
 * y agrega la carrocería.
 */
public class Camioneta extends Vehiculo { // extends: hereda de Vehiculo.

    private static final long serialVersionUID = 2L;

    private TipoCarroceria carroceria; // Dato propio, privado.

    /**
     * Constructor vacío.
     */
    public Camioneta() {
    }

    /**
     * Crea una camioneta validando todos sus datos.
     *
     * @param patente   identificador único
     * @param marca     marca
     * @param modelo    modelo
     * @param anio      año de fabricación
     * @param color     color
     * @param km        kilometraje (0 si es nuevo)
     * @param precio    valor comercial en pesos
     * @param condicion nuevo o usado
     * @param carroceria la carrocería
     * @throws AnioInvalidoException si el año está fuera de rango
     * @throws DatoInvalidoException si algún otro dato es inválido
     */
    public Camioneta(String patente, String marca, String modelo, Integer anio, String color,
                     Integer km, Double precio, Condicion condicion, TipoCarroceria carroceria)
            throws AnioInvalidoException, DatoInvalidoException {
        super(patente, marca, modelo, anio, color, km, precio, condicion); // Valida los datos comunes.
        this.carroceria = requerir(carroceria, "carrocería");
    }

    /**
     * Devuelve el valor de carroceria.
     *
     * @return la carrocería
     */
    public TipoCarroceria getCarroceria() {
        return carroceria;
    }

    /**
     * Establece el valor de carroceria.
     *
     * @param carroceria nuevo valor de: la carrocería
     * @throws DatoInvalidoException si es nulo
     */
    public void setCarroceria(TipoCarroceria carroceria) throws DatoInvalidoException {
        this.carroceria = requerir(carroceria, "carrocería");
    }

    /**
     * Sobrescribe el método de {@link Mostrable}: cada tipo de vehículo arma su
     * propio detalle (polimorfismo).
     *
     * @return detalle con los datos comunes y la carrocería
     */
    @Override
    public String mostrarDetalle() {
        return "CAMIONETA: " + toString() + " - Carrocería: " + carroceria;
    }
}
