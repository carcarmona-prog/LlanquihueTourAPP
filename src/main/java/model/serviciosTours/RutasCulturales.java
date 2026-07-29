package model.serviciosTours;

import interfaces.Registrable;

/**
 * Clase que contiene los atributos de servicio de Rutas Culturales.
 * Extiende de ExcursionPersonalizada los atributos e implementa interfaz Registrable y Mostrable.
 */

public class RutasCulturales extends ExcursionPersonalizada implements Registrable {

    private int numeroDeParadas;

    public RutasCulturales(String tipoDeActividad, String nombre, int duracion, int precio, int numeroDeParadas) {
        super(tipoDeActividad, nombre, duracion, precio);
        this.numeroDeParadas = numeroDeParadas;
    }

    public int getNumeroDeParadas() {
        return numeroDeParadas;
    }

    public void setNumeroDeParadas(int numeroDeParadas) {
        this.numeroDeParadas = numeroDeParadas;
    }
    @Override
    public void registrar() {
        System.out.println("Registrando Rutas Culturales");
    }
    @Override
    public String mostrarDatos() {
        return "Rutas Culturales -> Tipo de actividad: " + tipoDeActividad + "\n"
                + "Nombre de la actividad: " + nombre + "\n"
                + "Duración: " + duracion + "\n"
                + "Precio: " + precio + "\n"
                + "Número de paradas: " + numeroDeParadas;
    }
    @Override
    public String toString() {
        return mostrarDatos();
    }
}
