package data;

import interfaces.ContratoGestor;


import java.io.*;
import java.util.ArrayList;
import java.util.List;


/**
 * Clase genérica que gestiona una lista de elementos.
 * @param <T> Tipo de elementos que se almacenarán en la lista.
 * Utilizamos contratos de comportamiento para mayor flexibilidad de código para futuras
 * mejoras.
 */
public class Gestor<T> implements ContratoGestor<T>{

    private final List<T> lista = new ArrayList<T>();

    @Override
    public void agregar(T elemento) {
        lista.add(elemento);
    }

    @Override
    public List<T> obtenerLista() {
        return lista;
    }
}







