package model.serviciosTours;

import interfaces.Registrable;

/**
 * Clase que contiene los atributos de servicio de las Rutas Culturales.
 * Extiende de ExcursionPersonalizada los atributos e implementa interfaz Registrable y Mostrable.
 */


public class PaseosLacustres extends ExcursionPersonalizada implements Registrable {

    private String tipoDeNavegacion;

    public PaseosLacustres(String tipoDeActividad, String nombre, int duracion, int precio, String tipoDeNavegacion) {
        super(tipoDeActividad, nombre, duracion, precio);
        this.tipoDeNavegacion = tipoDeNavegacion;
    }

    public String getTipoDeNavegacion() {
        return tipoDeNavegacion;
    }

    public void setTipoDeNavegacion(String tipoDeNavegacion) {
        this.tipoDeNavegacion = tipoDeNavegacion;
    }
    @Override
    public void registrar() {
        System.out.println("Registrando -> paseo de lacustres");
    }

    @Override
    public String mostrarDatos() {
        return "Paseo de lacustres -> Nombre del paseo: " + nombre + "\n"
                + "Duración: " + duracion + "\n"
                + "Precio: " + precio + "\n"
                + "Tipo de navegación: " + tipoDeNavegacion;
    }

    @Override
    public  String toString(){
        return mostrarDatos();
    }
}
