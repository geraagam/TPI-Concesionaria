package concesionaria.modelo;

import concesionaria.excepciones.AnioInvalidoException;

public class Auto extends Vehiculo { // Auto hereda los datos comunes de Vehiculo.

    private static final long serialVersionUID = 1L; // Mantiene estable la version guardada de Auto.

    private TipoCarroceria carroceria; // Dato propio del auto.

    public Auto() { // Constructor sin argumentos para la convencion JavaBean.
    } // Fin del constructor vacio.

    public Auto(String patente, String marca, String modelo, Integer anio, String color, // Recibe los datos comunes.
                Integer km, Condicion condicion, TipoCarroceria carroceria) // Recibe tambien la carroceria.
            throws AnioInvalidoException { // Puede fallar si Vehiculo rechaza el anio.
        super(patente, marca, modelo, anio, color, km, condicion); // Inicializa los atributos heredados.
        this.carroceria = carroceria; // Guarda el dato especifico del auto.
    } // Fin del constructor completo.

    public TipoCarroceria getCarroceria() { // Getter para consultar la carroceria.
        return carroceria; // Devuelve el valor.
    } // Fin de getCarroceria().

    public void setCarroceria(TipoCarroceria carroceria) { // Setter para cambiar la carroceria.
        this.carroceria = carroceria; // Actualiza el valor.
    } // Fin de setCarroceria().

    @Override // Implementa el metodo declarado por Mostrable.
    public void mostrarDetalle() { // Presenta el detalle particular de un auto.
        System.out.println("AUTO: " + toString() + " - Carrocería: " + carroceria); // Incluye datos base y carroceria.
    } // Fin de mostrarDetalle().
} // Fin de Auto.
