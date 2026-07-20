package interfaces;

/**
 * Interface para determinar acciones establecidas en el gestorElementos al momento de leer y guardar datos.
 */

public interface Persistencia {

   void  guardarEnArchivo(String ruta);
   void  cargarDesdeArchivo(String ruta);


}
