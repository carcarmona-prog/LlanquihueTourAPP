package model.clientes;

import interfaces.Registrable;
import model.comun.Direccion;
import model.comun.Rut;
import model.personal.Personal;

/**
 * Clase contenedora de los atributos para uso de datos de los clientes.
 * Extiende atributos de Persona para simplificar el código.
 */


public class Cliente extends Personal implements Registrable {

    private String NumeroDeCliente;

    public Cliente(String nombre, int edad, Rut rut, Direccion direccion, String email, String telefono, String numeroDeCliente) {
        super(nombre, edad, rut, direccion, email, telefono);
        NumeroDeCliente = numeroDeCliente;
    }

    public String getNumeroDeCliente() {
        return NumeroDeCliente;
    }

    public void setNumeroDeCliente(String numeroDeCliente) {
        NumeroDeCliente = numeroDeCliente;
    }

    @Override
    public void registrar() {
        System.out.println("Registrando -> Cliente");
    }
    @Override
    public String mostrarDatos() {
        return "Cliente -> Nombre: " + nombre + "\n"
                + "Edad: " + edad + "\n"
                + "RUT: " + rut + "\n"
                + "Dirección: " + direccion + "\n"
                + "Email: " + email + "\n"
                + "Teléfono: " + telefono + "\n"
                + "Número de cliente: " + NumeroDeCliente;
    }

    @Override
    public String toString(){
        return mostrarDatos();
    }
}
