package util;

/**
 * Creamos una excepción personalizada que extiende de Exception,
 * para validar datos de posibles errores al ingresar rut.
 */

public class RutInvalidoException extends Exception {
    public RutInvalidoException(String message) {
        super(message);
    }
}
