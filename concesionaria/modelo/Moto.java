package concesionaria.modelo;

import concesionaria.excepciones.AnioInvalidoException;

public class Moto extends Vehiculo { // Moto hereda los datos comunes de Vehiculo.

    private static final long serialVersionUID = 1L; // Mantiene estable la version guardada de Moto.

    private TipoMoto tipo; // Dato propio de una moto.

    public Moto() { // Constructor sin argumentos para la convencion JavaBean.
    } // Fin del constructor vacio.

    public Moto(String patente, String marca, String modelo, Integer anio, String color, // Recibe los datos comunes.
                Integer km, Condicion condicion, TipoMoto tipo) // Recibe tambien el tipo de moto.
            throws AnioInvalidoException { // Puede fallar si Vehiculo rechaza el anio.
        super(patente, marca, modelo, anio, color, km, condicion); // Inicializa los atributos heredados.
        this.tipo = tipo; // Guarda el dato especifico de la moto.
    } // Fin del constructor completo.

    public TipoMoto getTipo() { // Getter para consultar el tipo.
        return tipo; // Devuelve el valor.
    } // Fin de getTipo().

    public void setTipo(TipoMoto tipo) { // Setter para cambiar el tipo.
        this.tipo = tipo; // Actualiza el valor.
    } // Fin de setTipo().

    @Override // Implementa el metodo declarado por Mostrable.
    public void mostrarDetalle() { // Presenta el detalle particular de una moto.
        System.out.println("MOTO: " + toString() + " - Tipo: " + tipo); // Incluye datos base y tipo.
    } // Fin de mostrarDetalle().
} // Fin de Moto.
