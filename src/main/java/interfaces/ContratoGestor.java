package interfaces;

/**
 * Contrato de comportamiento para el Gestor<t> e implementa agregar() y obtenerLista().
 *@param <T> Lista dinámica que espera una lista indeterminada.
 */

public interface ContratoGestor<T> {

void agregar(T elemento);

java.util.List<T>obtenerLista();
}