package model.personal;

import interfaces.Registrable;
import model.comun.Direccion;
import model.comun.Rut;

/**
 * Clase para los atributos de los guías turísticos que pertenecen a Llanquihue tour.
 * Implementa contrato Registrable y Mostrable.
 */

public class Guias extends Personal implements Registrable {

    private String idiomas;

    public Guias(String nombre, int edad, Rut rut, Direccion direccion, String email, String telefono, String idiomas) {
        super(nombre, edad, rut, direccion, email, telefono);
        this.idiomas = idiomas;
    }

    public String getIdiomas() {
        return idiomas;
    }

    public void setIdiomas(String idiomas) {
        this.idiomas = idiomas;
    }

    @Override
    public void registrar() {
        System.out.println("Registrando -> Guia Turístico");
    }

    @Override
    public String mostrarDatos() {
        return "Guia Turístico -> Nombre: " + nombre + "\n"
                + "Edad: " + edad + "\n"
                + "RUT: " + rut + "\n"
                + "Dirección: " + direccion + "\n"
                + "Email: " + email + "\n"
                + "Teléfono: " + telefono + "\n"
                + "Idiomas: " + idiomas;
    }
}
