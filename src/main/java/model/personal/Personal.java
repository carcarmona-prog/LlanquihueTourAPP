package model.personal;

import interfaces.Mostrable;
import interfaces.Registrable;
import model.comun.Direccion;
import model.comun.Rut;

/**
 * Superclase que hereda atributos reutilizables para las distintas clases del programa.
 * Implementa contratos de comportamiento Registrable, Mostrable.
 */

public class Personal implements Registrable, Mostrable {

    protected String nombre;
    protected int edad ;
    protected Rut rut;
    protected Direccion direccion;
    protected String email;
    protected String telefono;

    public Personal(String nombre, int edad, Rut rut, Direccion direccion, String email, String telefono) {
        this.nombre = nombre;
        this.edad = edad;
        this.rut = rut;
        this.direccion = direccion;
        this.email = email;
        this.telefono = telefono;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public Rut getRut() {
        return rut;
    }

    public void setRut(Rut rut) {
        this.rut = rut;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public void registrar() {
        System.out.println("Registrando -> personal");
    }

    @Override
    public String mostrarDatos() {
        return "Personal -> Nombre: " + nombre + "\n"
                + "Edad: " + edad + "\n"
                + "RUT: " + rut + "\n"
                + "Dirección: " + direccion + "\n"
                + "Email: " + email + "\n"
                + "Teléfono: " + telefono;
    }
    @Override
    public String toString() {
        return mostrarDatos();
    }
}
