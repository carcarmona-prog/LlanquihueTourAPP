package model.contratistas;

/**
 * Clase para utilizar datos de los Proveedores en el sistema,
 * utiliza extends para sus atributos e implementa Interfaces para determinar su comportamiento.
 */

import interfaces.Registrable;
import model.comun.Direccion;
import model.comun.Rut;

public class Proveedores extends ColaboradoresExternos implements Registrable {

    private String servicio;

    public Proveedores(String nombreEmpresa, String representante, Rut rut, String email, String telefono, Direccion direccion, String servicio) {
        super(nombreEmpresa, representante, rut, email, telefono, direccion);
        this.servicio = servicio;
    }

    public String getServicio() {
        return servicio;
    }

    public void setServicio(String servicio) {
        this.servicio = servicio;
    }

    @Override
    public void registrar() {
        System.out.println("Registrando -> proveedores ");
    }

    @Override
    public String mostrarDatos() {
        return "Nombre del proveedor: " + nombreEmpresa + "\n"
                + "Representante: " + representante + "\n"
                + "RUT: " + rut + "\n"
                + "Email: " + email + "\n"
                + "Teléfono: " + telefono + "\n"
                + "Dirección: " + direccion + "\n"
                + "Servicio: " + servicio;
    }
}
