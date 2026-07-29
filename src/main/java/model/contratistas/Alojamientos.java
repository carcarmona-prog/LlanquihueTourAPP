package model.contratistas;


import interfaces.Registrable;
import model.comun.Direccion;
import model.comun.Rut;

/**
 * Clase para determinar el uso de los datos de los alojamientos por ingresar o ya existentes.
 */

public class Alojamientos extends ColaboradoresExternos implements Registrable {

    private int precioPorNoche;

    public Alojamientos(String nombreEmpresa, String representante, Rut rut, String email, String telefono, Direccion direccion, int precioPorNoche) {
        super(nombreEmpresa, representante, rut, email, telefono, direccion);
        this.precioPorNoche = precioPorNoche;
    }

    public int getPrecioPorNoche() {
        return precioPorNoche;
    }

    public void setPrecioPorNoche(int precioPorNoche) {
        this.precioPorNoche = precioPorNoche;
    }

    @Override
    public void registrar() {
        System.out.println("Registrando -> Alojamiento");
    }
    @Override
    public String mostrarDatos() {
        return "Nombre del Alojamiento: " + nombreEmpresa + "\n"
                + "Representante: " + representante + "\n"
                + "RUT: " + rut + "\n"
                + "Email: " + email + "\n"
                + "Teléfono: " + telefono + "\n"
                + "Dirección: " + direccion + "\n"
                + "Precio por noche: " + precioPorNoche + " ($)";
    }
    @Override
    public String toString(){
        return mostrarDatos();
    }
}
