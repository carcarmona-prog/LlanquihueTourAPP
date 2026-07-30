package ui;

import javax.swing.*;

/**
 * Lanza la interfaz Swing. Convive con Main.java (consola) — son dos
 * puntos de entrada independientes sobre la misma capa de datos.
 */
public class MainSwing {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(()->new VentanaPrincipal().setVisible(true));
    }
}
