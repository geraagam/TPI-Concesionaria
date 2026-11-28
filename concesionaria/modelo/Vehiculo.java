package concesionaria.modelo;

import java.io.Serializable; // Habilita guardar objetos Vehiculo y sus clases hijas.

import concesionaria.excepciones.AnioInvalidoException;

/**
 * Clase abstracta que representa un vehículo.
 * Es un JavaBean: atributos privados, constructor vacío, getters y setters.
 */
public abstract class Vehiculo implements Mostrable, Serializable { // Modelo padre y base de Auto/Moto.

    private static final long serialVersionUID = 1L; // Identificador de version para serializacion.

    private String patente; // Patente del vehiculo, que lo identifica de manera unica.
    private String marca; // Marca del vehiculo.
    private String modelo; // Modelo del vehiculo.
    private Integer anio; // Integer es la clase wrapper de int.
    private String color; // Color del vehiculo.
    private Integer km; // Integer permite representar kilometros como objeto.
    private Condicion condicion; // Estado del vehiculo: nuevo o usado.

    public Vehiculo() { // Constructor sin argumentos usado por la convencion JavaBean.
    } // Fin del constructor vacio.

    public Vehiculo(String patente, String marca, String modelo, Integer anio, String color, // Constructor con los datos compartidos.
                    Integer km, Condicion condicion) throws AnioInvalidoException { // Declara el error de anio.
        this.patente = patente;
        // El anio debe estar dentro de un rango razonable.
        if (anio < 1900 || anio > 2026) { // Rechaza anios anteriores a 1900 o posteriores a 2026.
            throw new AnioInvalidoException("El año " + anio + " no es válido"); // Comunica el dato incorrecto.
        } // Fin de la validacion del anio.
        this.marca = marca; // Guarda la marca recibida.
        this.modelo = modelo; // Guarda el modelo recibido.
        this.anio = anio; // Guarda el anio recibido.
        this.color = color; // Guarda el color recibido.
        this.km = km; // Guarda el kilometraje recibido.
        this.condicion = condicion; // Guarda la condicion recibida.
    } // Fin del constructor con datos.

    public String getPatente() { // Getter: permite consultar la patente.
        return patente; // Devuelve el atributo privado.
    } // Fin de getPatente().

    public String getMarca() { // Getter: permite consultar la marca.
        return marca; // Devuelve el atributo privado.
    } // Fin de getMarca().

    public void setMarca(String marca) { // Setter: permite cambiar la marca.
        this.marca = marca; // Actualiza el atributo.
    } // Fin de setMarca().

    public String getModelo() { // Getter: permite consultar el modelo.
        return modelo; // Devuelve el atributo privado.
    } // Fin de getModelo().

    public void setModelo(String modelo) { // Setter: permite cambiar el modelo.
        this.modelo = modelo; // Actualiza el atributo.
    } // Fin de setModelo().

    public Integer getAnio() { // Getter: permite consultar el anio.
        return anio; // Devuelve el atributo privado.
    } // Fin de getAnio().

    public void setAnio(Integer anio) { // Setter: permite cambiar el anio.
        this.anio = anio; // Actualiza el atributo.
    } // Fin de setAnio().

    public String getColor() { // Getter: permite consultar el color.
        return color; // Devuelve el atributo privado.
    } // Fin de getColor().

    public void setColor(String color) { // Setter: permite cambiar el color.
        this.color = color; // Actualiza el atributo.
    } // Fin de setColor().

    public Integer getKm() { // Getter: permite consultar el kilometraje.
        return km; // Devuelve el atributo privado.
    } // Fin de getKm().

    public void setKm(Integer km) { // Setter: permite cambiar el kilometraje.
        this.km = km; // Actualiza el atributo.
    } // Fin de setKm().

    public Condicion getCondicion() { // Getter: permite consultar la condicion.
        return condicion; // Devuelve el atributo privado.
    } // Fin de getCondicion().

    public void setCondicion(Condicion condicion) { // Setter: permite cambiar la condicion.
        this.condicion = condicion; // Actualiza el atributo.
    } // Fin de setCondicion().

    @Override // Reemplaza la representacion generica heredada de Object.
    public String toString() { // Construye un resumen legible del vehiculo.
        return patente + " - " + marca + " " + modelo + " " + anio + " - " + color // Combina patente, marca, modelo, anio y color.
                + " - " + km + " km - " + condicion; // Agrega kilometraje y condicion.
    } // Fin de toString().

    @Override // Define la comparacion usada, entre otros lugares, por contains().
    public boolean equals(Object obj) { // Decide si dos vehiculos cuentan como iguales.
        if (this == obj) { // Comprueba si ambas referencias apuntan al mismo objeto.
            return true; // El objeto es igual a si mismo.
        } // Fin de la primera comprobacion.
        if (obj == null || getClass() != obj.getClass()) { // Rechaza null y tipos distintos.
            return false; // No son vehiculos comparables como iguales.
        } // Fin de la comprobacion de tipo.
        Vehiculo otro = (Vehiculo) obj; // Convierte el objeto para comparar sus datos.
        return patente.equals(otro.patente); // Compara la patente.
    } // Fin de equals().

    @Override // Mantiene coherencia con equals() para colecciones basadas en hash.
    public int hashCode() { // Calcula un codigo con los mismos datos comparados.
        return patente.hashCode(); // Devuelve el codigo.
    } // Fin de hashCode().
} // Fin de la clase abstracta Vehiculo.
