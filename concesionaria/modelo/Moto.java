package concesionaria.modelo; // Paquete del modelo.

import concesionaria.excepciones.AnioInvalidoException; // Año fuera de rango.
import concesionaria.excepciones.DatoInvalidoException; // Dato que incumple una regla.

/**
 * Representa una motocicleta. Hereda los datos comunes de {@link Vehiculo}
 * y agrega el estilo de moto.
 */
public class Moto extends Vehiculo { // extends: hereda de Vehiculo.

    private static final long serialVersionUID = 2L;

    private TipoMoto tipo; // Dato propio, privado.

    /**
     * Constructor vacío.
     */
    public Moto() {
    }

    /**
     * Crea una moto validando todos sus datos.
     *
     * @param patente   identificador único
     * @param marca     marca
     * @param modelo    modelo
     * @param anio      año de fabricación
     * @param color     color
     * @param km        kilometraje (0 si es nuevo)
     * @param precio    valor comercial en pesos
     * @param condicion nuevo o usado
     * @param tipo el estilo de moto
     * @throws AnioInvalidoException si el año está fuera de rango
     * @throws DatoInvalidoException si algún otro dato es inválido
     */
    public Moto(String patente, String marca, String modelo, Integer anio, String color,
                Integer km, Double precio, Condicion condicion, TipoMoto tipo)
            throws AnioInvalidoException, DatoInvalidoException {
        super(patente, marca, modelo, anio, color, km, precio, condicion); // Valida los datos comunes.
        this.tipo = requerir(tipo, "tipo de moto");
    }

    /**
     * Devuelve el valor de tipo.
     *
     * @return el estilo de moto
     */
    public TipoMoto getTipo() {
        return tipo;
    }

    /**
     * Establece el valor de tipo.
     *
     * @param tipo nuevo valor de: el estilo de moto
     * @throws DatoInvalidoException si es nulo
     */
    public void setTipo(TipoMoto tipo) throws DatoInvalidoException {
        this.tipo = requerir(tipo, "tipo de moto");
    }

    /**
     * Sobrescribe el método de {@link Mostrable}: cada tipo de vehículo arma su
     * propio detalle (polimorfismo).
     *
     * @return detalle con los datos comunes y el estilo de moto
     */
    @Override
    public String mostrarDetalle() {
        return "MOTO: " + toString() + " - Tipo: " + tipo;
    }
}
