package model.personal;

/**
 * Clase para distribuir datos y atributos de los operadores locales.
 * Implementa contrato Registrable y Mostrable.
 */

import interfaces.Registrable;
import model.comun.Direccion;
import model.comun.Rut;


public class OperadorLocal extends Personal implements Registrable {

    private String especialidad;


    public OperadorLocal(String nombre, int edad, Rut rut, Direccion direccion, String email, String telefono, String especialidad) {
        super(nombre, edad, rut, direccion, email, telefono);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public String mostrarDatos() {
        return "Operador Local -> Nombre: " + nombre + "\n"
                + "Edad: " + edad + "\n"
                + "RUT: " + rut + "\n"
                + "Dirección: " + direccion + "\n"
                + "Email: " + email + "\n"
                + "Teléfono: " + telefono + "\n"
                + "Especialidad: " + especialidad;
    }

    @Override
    public void registrar() {
        System.out.println(" Registrando -> Operador Local. ");
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }
}
