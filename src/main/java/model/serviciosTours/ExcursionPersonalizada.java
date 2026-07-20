package model.serviciosTours;

import interfaces.Registrable;

/**
 * Clase que contiene los atributos de servicio de las Excursion Personalised.
 * Extiende los atributos para las subclases e implementa interfaz Registrable y Mostrable.
 */

public class ExcursionPersonalizada implements Registrable {

    protected String tipoDeActividad;
    protected String nombre;
    protected int duracion;
    protected int precio;

    public ExcursionPersonalizada(String tipoDeActividad, String nombre, int duracion, int precio) {
        this.tipoDeActividad = tipoDeActividad;
        this.nombre = nombre;
        this.duracion = duracion;
        this.precio = precio;
    }

    public String getTipoDeActividad() {
        return tipoDeActividad;
    }

    public void setTipoDeActividad(String tipoDeActividad) {
        this.tipoDeActividad = tipoDeActividad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    @Override
    public void registrar() {
        System.out.println("Registrando -> Excursion personalizada.");
    }

    @Override
    public String mostrarDatos() {
        return "Excursion personalizada -> Tipo de actividad: " + tipoDeActividad + ", Nombre de la actividad: " + nombre + ", Duración estimada: " + duracion + ", Precio: " + precio;
    }
    @Override
    public String toString() {
        return mostrarDatos();
    }
}
