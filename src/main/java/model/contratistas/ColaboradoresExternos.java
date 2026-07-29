package model.contratistas;


import interfaces.Registrable;
import model.comun.Direccion;
import model.comun.Rut;

/**
 * Clase para los colaboradores externos que también trabaja como superclase,
 * para las demás clases del package (contratistas).
 */

public class ColaboradoresExternos implements Registrable {

    protected  String nombreEmpresa;
    protected String representante;
    protected Rut rut;
    protected String email;
    protected String telefono;
    protected Direccion direccion;


    public ColaboradoresExternos(String nombreEmpresa, String representante, Rut rut, String email, String telefono, Direccion direccion) {
        this.nombreEmpresa = nombreEmpresa;
        this.representante = representante;
        this.rut = rut;
        this.email = email;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    public String getNombreEmpresa() {
        return nombreEmpresa;
    }

    public void setNombreEmpresa(String nombreEmpresa) {
        this.nombreEmpresa = nombreEmpresa;
    }

    public String getRepresentante() {
        return representante;
    }

    public void setRepresentante(String representante) {
        this.representante = representante;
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

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    public Rut getRut() {
        return rut;
    }

    public void setRut(Rut rut) {
        this.rut = rut;
    }


    @Override
    public void registrar() {
        System.out.println("Registrando Colaboradores Externos");
    }

    @Override
    public String mostrarDatos() {
        return "Nombre de la empresa: " + nombreEmpresa + "\n"
                + "Representante: " + representante + "\n"
                + "RUT: " + rut + "\n"
                + "Email: " + email + "\n"
                + "Teléfono: " + telefono + "\n"
                + "Dirección: " + direccion;
    }
    @Override
    public String toString() {
        return mostrarDatos();
    }
}
