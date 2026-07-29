package ui;

import data.Gestor;
import data.GestorDatos;
import interfaces.Registrable;
import model.clientes.Cliente;
import model.comun.Direccion;
import model.comun.Rut;
import model.contratistas.Alojamientos;
import model.contratistas.ColaboradoresExternos;
import model.contratistas.Proveedores;
import model.personal.Guias;
import model.personal.OperadorLocal;
import model.personal.Personal;
import model.serviciosTours.ExcursionPersonalizada;
import model.serviciosTours.PaseosLacustres;
import model.serviciosTours.RutasCulturales;
import model.serviciosTours.ToursGastronomicos;
import util.RutInvalidoException;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Clase principal donde creamos la logiica I/O del programa.
 */

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final GestorDatos gestorDatos = new GestorDatos();

    private static final Gestor<Registrable> gestorServicios = new Gestor<>();
    private static final Gestor<Registrable> gestorPersonal = new Gestor<>();
    private static final Gestor<Registrable> gestorContratistas = new Gestor<>();
    private static final Gestor<Registrable> gestorClientes = new Gestor<>();

    public static void main(String[] args) {
        cargarDatos();

        int opcion;
        do {
            mostrarMenuPrincipal();
            opcion = leerEntero("Elige una opción: ");
            switch (opcion) {
                case 1 -> menuServicios();
                case 2 -> menuPersonal();
                case 3 -> menuContratistas();
                case 4 -> menuClientes();
                case 0 -> {
                    guardarDatos();
                    System.out.println("Datos guardados.");
                }
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    // =========================================================
    // Carga / guardado general colecciones que sostienen los datos del programa usando la lista dinámica.
    // =========================================================

    private static void cargarDatos() {
        gestorDatos.cargarTodos(gestorServicios);
        gestorDatos.cargarTodoElPersonal(gestorPersonal);
        gestorDatos.cargarTodosLosContratistas(gestorContratistas);
        gestorDatos.cargarClientes(gestorClientes);
    }

    private static void guardarDatos() {
        gestorDatos.guardarTodos(gestorServicios.obtenerLista());
        gestorDatos.guardarTodoElPersonal(gestorPersonal.obtenerLista());
        gestorDatos.guardarTodosLosContratistas(gestorContratistas.obtenerLista());
        gestorDatos.guardarClientes(filtrarClientes(gestorClientes.obtenerLista()));
    }

    private static List<Cliente> filtrarClientes(List<Registrable> lista) {
        List<Cliente> clientes = new ArrayList<>();
        for (Registrable r : lista) {
            if (r instanceof Cliente c) clientes.add(c); //Esta es la sintaxis moderna de Java (pattern matching for instanceof, desde Java 16): en una sola línea,
                                                         // Pregunta "¿este Registrable es en realidad un Cliente?", y si la respuesta es sí,
                                                         // automáticamente lo castea y te lo entrega ya con el tipo correcto en la variable c
                                                          // — sin necesitar un cast manual como (Cliente) r. Ese c ya es de tipo Cliente,
                                                          //así que clientes.add(c) es perfectamente válido: estás agregando un Cliente a un List<Cliente>.
        }
        return clientes;
    }

    // =========================================================
    // Menú principal
    // =========================================================

    private static void mostrarMenuPrincipal() {
        System.out.println("\n==================================================");
        System.out.println(" LLANQUIHUE TOURS - MENÚ PRINCIPAL");
        System.out.println("==================================================");
        System.out.println("1. Servicios turísticos");
        System.out.println("2. Personal");
        System.out.println("3. Contratistas");
        System.out.println("4. Clientes");
        System.out.println("0. Guardar y salir");
        System.out.println("La opción de eliminar por nombre se encuentra dentro de cada servicio.");
    }

    // =========================================================
    // Servicios turísticos
    // =========================================================

    private static void menuServicios() {
        int opcion;
        do {
            System.out.println("\n--- SERVICIOS TURÍSTICOS ---");
            System.out.println("1. Agregar excursión personalizada");
            System.out.println("2. Agregar paseo lacustre");
            System.out.println("3. Agregar ruta cultural");
            System.out.println("4. Agregar tour gastronómico");
            System.out.println("5. Ver todos los servicios");
            System.out.println("6. Eliminar por nombre");
            System.out.println("0. Volver");
            opcion = leerEntero("Elige una opción: ");
            switch (opcion) {
                case 1 -> agregarExcursionPersonalizada();
                case 2 -> agregarPaseoLacustre();
                case 3 -> agregarRutaCultural();
                case 4 -> agregarTourGastronomico();
                case 5 -> imprimirLista(gestorServicios.obtenerLista(), "SERVICIOS TURÍSTICOS");
                case 6 -> eliminarPorNombre(gestorServicios, "Nombre del servicio a eliminar: ");
                case 0 -> {}
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    private static void agregarExcursionPersonalizada() {
        String tipoDeActividad = leerTexto("Tipo de actividad: ");
        String nombre = leerTexto("Nombre: ");
        int duracion = leerEntero("Duración (horas): ");
        int precio = leerEntero("Precio: ");
        gestorServicios.agregar(new ExcursionPersonalizada(tipoDeActividad, nombre, duracion, precio));
        System.out.println("Excursión personalizada agregada.");
    }

    private static void agregarPaseoLacustre() {
        String tipoDeActividad = leerTexto("Tipo de actividad: ");
        String nombre = leerTexto("Nombre: ");
        int duracion = leerEntero("Duración (horas): ");
        int precio = leerEntero("Precio: ");
        String tipoDeNavegacion = leerTexto("Tipo de navegación: ");
        gestorServicios.agregar(new PaseosLacustres(tipoDeActividad, nombre, duracion, precio, tipoDeNavegacion));
        System.out.println("Paseo lacustre agregado.");
    }

    private static void agregarRutaCultural() {
        String tipoDeActividad = leerTexto("Tipo de actividad: ");
        String nombre = leerTexto("Nombre: ");
        int duracion = leerEntero("Duración (horas): ");
        int precio = leerEntero("Precio: ");
        int numeroDeParadas = leerEntero("Número de paradas: ");
        gestorServicios.agregar(new RutasCulturales(tipoDeActividad, nombre, duracion, precio, numeroDeParadas));
        System.out.println("Ruta cultural agregada.");
    }

    private static void agregarTourGastronomico() {
        String tipoDeActividad = leerTexto("Tipo de actividad: ");
        String nombre = leerTexto("Nombre: ");
        int duracion = leerEntero("Duración (horas): ");
        int precio = leerEntero("Precio: ");
        String tipoDeTransporte = leerTexto("Tipo de transporte: ");
        gestorServicios.agregar(new ToursGastronomicos(tipoDeActividad, nombre, duracion, precio, tipoDeTransporte));
        System.out.println("Tour gastronómico agregado.");
    }

    // =========================================================
    // Personal
    // =========================================================

    private static void menuPersonal() {
        int opcion;
        do {
            System.out.println("\n--- PERSONAL ---");
            System.out.println("1. Agregar personal genérico");
            System.out.println("2. Agregar guía turístico");
            System.out.println("3. Agregar operador local");
            System.out.println("4. Ver todo el personal");
            System.out.println("5. Eliminar por nombre");
            System.out.println("0. Volver");
            opcion = leerEntero("Elige una opción: ");
            switch (opcion) {
                case 1 -> agregarPersonal();
                case 2 -> agregarGuia();
                case 3 -> agregarOperador();
                case 4 -> imprimirLista(gestorPersonal.obtenerLista(), "PERSONAL");
                case 5 ->eliminarPorNombre(gestorPersonal,"Nombre del personal por eliminar: ");
                case 0 -> {}
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    private static void agregarPersonal() {
        String nombre = leerTexto("Nombre: ");
        int edad = leerEntero("Edad: ");
        Rut rut = leerRut();
        Direccion direccion = leerDireccion();
        String email = leerTexto("Email: ");
        String telefono = leerTexto("Teléfono: ");
        gestorPersonal.agregar(new Personal(nombre, edad, rut, direccion, email, telefono));
        System.out.println("Personal agregado.");
    }

    private static void agregarGuia() {
        String nombre = leerTexto("Nombre: ");
        int edad = leerEntero("Edad: ");
        Rut rut = leerRut();
        Direccion direccion = leerDireccion();
        String email = leerTexto("Email: ");
        String telefono = leerTexto("Teléfono: ");
        String idiomas = leerTexto("Idiomas: ");
        gestorPersonal.agregar(new Guias(nombre, edad, rut, direccion, email, telefono, idiomas));
        System.out.println("Guía turístico agregado.");
    }

    private static void agregarOperador() {
        String nombre = leerTexto("Nombre: ");
        int edad = leerEntero("Edad: ");
        Rut rut = leerRut();
        Direccion direccion = leerDireccion();
        String email = leerTexto("Email: ");
        String telefono = leerTexto("Teléfono: ");
        String especialidad = leerTexto("Especialidad: ");
        gestorPersonal.agregar(new OperadorLocal(nombre, edad, rut, direccion, email, telefono, especialidad));
        System.out.println("Operador local agregado.");
    }

    // =========================================================
    // Contratistas
    // =========================================================

    private static void menuContratistas() {
        int opcion;
        do {
            System.out.println("\n--- CONTRATISTAS ---");
            System.out.println("1. Agregar colaborador externo genérico");
            System.out.println("2. Agregar alojamiento");
            System.out.println("3. Agregar proveedor");
            System.out.println("4. Ver todos los contratistas");
            System.out.println("5. Eliminar por nombre");
            System.out.println("0. Volver");
            opcion = leerEntero("Elige una opción: ");
            switch (opcion) {
                case 1 -> agregarColaboradorExterno();
                case 2 -> agregarAlojamiento();
                case 3 -> agregarProveedor();
                case 4 -> imprimirLista(gestorContratistas.obtenerLista(), "CONTRATISTAS");
                case 5 -> eliminarPorNombre(gestorContratistas,"Nombre del contratista por eliminar");
                case 0 -> {}
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    private static void agregarColaboradorExterno() {
        String nombreEmpresa = leerTexto("Nombre de la empresa: ");
        String representante = leerTexto("Representante: ");
        Rut rut = leerRut();
        String email = leerTexto("Email: ");
        String telefono = leerTexto("Teléfono: ");
        Direccion direccion = leerDireccion();
        gestorContratistas.agregar(new ColaboradoresExternos(nombreEmpresa, representante, rut, email, telefono, direccion));
        System.out.println("Colaborador externo agregado.");
    }

    private static void agregarAlojamiento() {
        String nombreEmpresa = leerTexto("Nombre del alojamiento: ");
        String representante = leerTexto("Representante: ");
        Rut rut = leerRut();
        String email = leerTexto("Email: ");
        String telefono = leerTexto("Teléfono: ");
        Direccion direccion = leerDireccion();
        int precioPorNoche = leerEntero("Precio por noche: ");
        gestorContratistas.agregar(new Alojamientos(nombreEmpresa, representante, rut, email, telefono, direccion, precioPorNoche));
        System.out.println("Alojamiento agregado.");
    }

    private static void agregarProveedor() {
        String nombreEmpresa = leerTexto("Nombre del proveedor: ");
        String representante = leerTexto("Representante: ");
        Rut rut = leerRut();
        String email = leerTexto("Email: ");
        String telefono = leerTexto("Teléfono: ");
        Direccion direccion = leerDireccion();
        String servicio = leerTexto("Servicio que ofrece: ");
        gestorContratistas.agregar(new Proveedores(nombreEmpresa, representante, rut, email, telefono, direccion, servicio));
        System.out.println("Proveedor agregado.");
    }

    // =========================================================
    // Clientes
    // =========================================================

    private static void menuClientes() {
        int opcion;
        do {
            System.out.println("\n--- CLIENTES ---");
            System.out.println("1. Agregar cliente");
            System.out.println("2. Ver todos los clientes");
            System.out.println("3. Eliminar cliente");
            System.out.println("0. Volver");
            opcion = leerEntero("Elige una opción: ");
            switch (opcion) {
                case 1 -> agregarCliente();
                case 2 -> imprimirLista(gestorClientes.obtenerLista(), "CLIENTES");
                case 3 -> eliminarPorNombre(gestorClientes,"Nombre del cliente");
                case 0 -> {}
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    private static void agregarCliente() {
        String nombre = leerTexto("Nombre: ");
        int edad = leerEntero("Edad: ");
        Rut rut = leerRut();
        Direccion direccion = leerDireccion();
        String email = leerTexto("Email: ");
        String telefono = leerTexto("Teléfono: ");
        String numeroDeCliente = leerTexto("Número de cliente: ");
        gestorClientes.agregar(new Cliente(nombre, edad, rut, direccion, email, telefono, numeroDeCliente));
        System.out.println("Cliente agregado.");
    }

    // =========================================================
    // Ayudadores de entrada / salida por consola
    // =========================================================

    /**
     * Pide el RUT en un bucle hasta que sea válido — nunca devuelve null,
     * así los métodos que la llaman no necesitan chequear nada después.
     *    /**
     *      * Elimina de 'gestor' el primer elemento cuyo nombre coincida
     *      * (sin distinguir mayúsculas/minúsculas). Sirve para los 4 dominios
     *      * porque coincideNombre() compara contra la clase BASE de cada uno
     *      * (ExcursionPersonalizada, Personal, ColaboradoresExternos) — las
     *      * subclases heredan el getter, así que quedan cubiertas sin repetir
     *      * un "if" por cada una.
     *      */


    private static void eliminarPorNombre(Gestor<Registrable> gestor, String etiqueta) {
        String nombre = leerTexto(etiqueta);
        boolean eliminado = gestor.obtenerLista().removeIf(r -> coincideNombre(r, nombre));
        System.out.println(eliminado ? "Eliminado correctamente." : "No se encontró ningún registro con ese nombre.");
    }

    private static boolean coincideNombre(Registrable r, String nombre) {
        if (r instanceof ExcursionPersonalizada e) {
            return e.getNombre().equalsIgnoreCase(nombre);
        }
        if (r instanceof Personal p) {
            return p.getNombre().equalsIgnoreCase(nombre);
        }
        if (r instanceof ColaboradoresExternos c) {
            return c.getNombreEmpresa().equalsIgnoreCase(nombre);
        }
        return false;
    }


    private static Rut leerRut() {
        while (true) {
            System.out.print("RUT (formato xxxxxxxx-x): ");
            String texto = sc.nextLine();
            try {
                return new Rut(texto);
            } catch (RutInvalidoException e) {
                System.out.println(e.getMessage() + " Intenta de nuevo.");
            }
        }
    }

    private static Direccion leerDireccion() {
        String calle = leerTexto("Calle: ");
        String numero = leerTexto("Número: ");
        String comuna = leerTexto("Comuna: ");
        String region = leerTexto("Región: ");
        return new Direccion(calle, numero, comuna, region);
    }

    private static String leerTexto(String etiqueta) {
        System.out.print(etiqueta);
        return sc.nextLine();
    }

    private static int leerEntero(String etiqueta) {
        while (true) {
            System.out.print(etiqueta);
            String texto = sc.nextLine().trim();
            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un número entero válido (sin letras ni símbolos).");
            }
        }
    }

    private static void imprimirLista(List<Registrable> lista, String titulo) {
        System.out.println("\n==================================================");
        System.out.println(" " + titulo);
        System.out.println("==================================================");
        if (lista.isEmpty()) {
            System.out.println("(no hay datos registrados todavía)");
            return;
        }
        for (Registrable r : lista) {
            System.out.println(r.mostrarDatos());
            System.out.println("--------------------------------------------------");
        }

        System.out.println("Total: " + lista.size());
    }
}