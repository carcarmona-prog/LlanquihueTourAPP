package model.comun;


import util.RutInvalidoException;

/**
 * En esta clase nos aseguramos de crear una lógica de validación,
 * para evitar errores de tipeo al ingresar número de documentos de identificación.
 * implemento Registrable para mostrar el RUT registrado.
 */

public class Rut  {
    private String numero;

    public Rut(String numero)throws RutInvalidoException {
        setNumero(numero);
    }

    public String getNumero() {
        return numero;
    }

    /**
     * Aplicamos una lógica de validación en caso de que la línea sea null o no coincida con el patron establecido.
     */
    private static final String PATRON_RUT =  "[0-9]{7,8}-[0-9Kk]";

    public void setNumero(String numero) throws RutInvalidoException {
        if (numero == null || !numero.matches(PATRON_RUT)) {
            throw new RutInvalidoException("El Rut " + numero + " no es valido, debe seguir el patron: xxxxxxxx-x");
        }
        this.numero = numero;
    }


    public String mostrarDatos()throws RutInvalidoException {
        return "RUT: " + numero;
    }

    @Override
    public String toString() {
        try {
            return mostrarDatos();
        } catch (RutInvalidoException e) {
            throw new RuntimeException(e);
        }
    }
}
