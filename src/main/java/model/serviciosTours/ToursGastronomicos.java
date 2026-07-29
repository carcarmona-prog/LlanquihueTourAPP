package model.serviciosTours;

import interfaces.Registrable;

/**
 * Clase que contiene los atributos de servicio para Tour Gastronómicos.
 * Extiende de ExcursionPersonalizada los atributos e implementa interfaz Registrable y Mostrable.
 */

public class ToursGastronomicos extends ExcursionPersonalizada implements Registrable {

    private String tipoDeTransporte;

    public ToursGastronomicos(String tipoDeActividad, String nombre, int duracion, int precio, String tipoDeTransporte) {
        super(tipoDeActividad, nombre, duracion, precio);
        this.tipoDeTransporte = tipoDeTransporte;
    }

    public String getTipoDeTransporte() {
        return tipoDeTransporte;
    }

    public void setTipoDeTransporte(String tipoDeTransporte) {
        this.tipoDeTransporte = tipoDeTransporte;
    }

    @Override
    public void registrar() {
        System.out.println("Registrando -> Tours Gastronómicos");
    }

    @Override
    public String mostrarDatos() {
        return "Tours Gastronómicos -> Tipo De Actividad: " + tipoDeActividad + "\n"
                + "Nombre: " + nombre + "\n"
                + "Duración: " + duracion + "\n"
                + "Precio: " + precio + "\n"
                + "Tipo de Transporte: " + tipoDeTransporte;
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }
}

