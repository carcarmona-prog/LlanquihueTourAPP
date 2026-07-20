package model.comun;

import interfaces.Mostrable;

/**
 * Contiene los atributos "Direccion" clase comun para implementar en el sistema.
 */


public class Direccion implements Mostrable {

    private String calle;
    private String numero;
    private String comuna;
    private String region;

    public Direccion(String calle, String numero, String comuna, String region) {
        this.calle = calle;
        this.numero = numero;
        this.comuna = comuna;
        this.region = region;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getComuna() {
        return comuna;
    }

    public void setComuna(String comuna) {
        this.comuna = comuna;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }


    @Override
    public String mostrarDatos() {
        return "Calle: " + calle + " Numero: " + numero + " Comuna: " + comuna + " Region: " + region;
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }
}



