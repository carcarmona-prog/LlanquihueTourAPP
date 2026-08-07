package data;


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

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Gestor encargado de la lógica de lectura y persistencia del programa.
 * Métodos guardar y cargar para cada tipo de servicio o elemento.
 * Lista dinámica Registrable con el fin de unificar la gestion del programa.
 */


public class GestorDatos {

    private static final String CARPETA_SERVICIOS = "ArchivosDeTexto";

    private static final String RUTA_DATOS_CLIENTES = "ArchivosDeTexto/ClientesTxt/datosClientes.txt";
    private static final String RUTA_ALOJAMIENTOS = "ArchivosDeTexto/ContratistasTxt/Alojamientos.txt";
    private static final String RUTA_COLABORADORES_EXTERNOS = "ArchivosDeTexto/ContratistasTxt/ColaboladoresExternos.txt";
    private static final String RUTA_PROVEEDORES = "ArchivosDeTexto/ContratistasTxt/Proveedores.txt";
    private static final String RUTA_GUIAS = "ArchivosDeTexto/PersonalTxt/Guias.txt";
    private static final String RUTA_OPERADORES = "ArchivosDeTexto/PersonalTxt/Operadores.txt";
    private static final String RUTA_PERSONAL = "ArchivosDeTexto/PersonalTxt/Personal.txt";
    private static final String RUTA_EXCURSION_PERSONALIZADAS = "ArchivosDeTexto/ServiciosTxt/ExcursionesPersonalizadas.txt";
    private static final String RUTA_PASEOS_LACUSTRES = "ArchivosDeTexto/ServiciosTxt/PaseosLacustres.txt";
    private static final String RUTA_RUTAS_CULTURALES = "ArchivosDeTexto/ServiciosTxt/RutasCulturales.txt";
    private static final String RUTA_TOURS_GASTRONOMICOS = "ArchivosDeTexto/ServiciosTxt/ToursGastronomicos.txt";

    private static final String ENCABEZADO_EXCURSION_PERSONALIZADA = "tipoDeActividad;nombre;duración;precio";
    private static final String ENCABEZADO_PASEOS_LACUSTRES = "tipoDeActividad;nombre;duración;precio;tipo De Navegación";
    private static final String ENCABEZADO_RUTAS_CULTURALES = "tipoDeActividad;nombre;duración;precio;numeroDeParadas";
    private static final String ENCABEZADO_TOURS_GASTRONOMICOS = "tipoDeActividad;nombre;duración;precio;tipoDeTransporte";
    private static final String ENCABEZADO_CLIENTES = "nombre;edad;rut;dirección;email;teléfono;numero de cliente";
    private static final String ENCABEZADO_ALOJAMIENTOS = "nombre empresa;representante;rut;email;teléfono;dirección;precio por noche";
    private static final String ENCABEZADO_COLABORADORES_EXTERNOS = "nombreEmpresa;representante;Rut;email;teléfono;Dirección";
    private static final String ENCABEZADO_GUIAS = "nombre;edad;rut;dirección;email;teléfono;idiomas";
    private static final String ENCABEZADO_PERSONAL = "nombre;edad;dirección;email;teléfono";
    private static final String ENCABEZADO_OPERADORES = "nombre;edad;dirección;email;teléfono;especialidad";
    private static final String ENCABEZADO_PROVEEDORES = "nombre;edad;dirección;email;teléfono;servicio";



    public void guardarTodos(List<Registrable> gestorServicios) {
        List<PaseosLacustres> paseosLacustres = new ArrayList<>();
        List<RutasCulturales> rutasCulturales = new ArrayList<>();
        List<ToursGastronomicos> toursGastronomicos = new ArrayList<>();
        List<ExcursionPersonalizada> excursionPersonalizada = new ArrayList<>();
        for (Registrable registrable : gestorServicios) {
            // --- Servicios: subclases de ExcursionPersonalizada, SIEMPRE antes que la base ---
            if (registrable instanceof PaseosLacustres p) {
                paseosLacustres.add(p);
            } else if (registrable instanceof RutasCulturales r) {
                rutasCulturales.add(r);
            } else if (registrable instanceof ToursGastronomicos t) {
                toursGastronomicos.add(t);
            } else if (registrable instanceof ExcursionPersonalizada e) {
                excursionPersonalizada.add(e);

            }
     }
        guardarPaseosLacustres(paseosLacustres);
        guardarRutasCulturales(rutasCulturales);
        guardarToursGastronomicos(toursGastronomicos);
        guardarExcursionesPersonalizadas(excursionPersonalizada);


    }



    public void cargarTodos(Gestor<Registrable> gestorServicios) {
        cargarExcursionesPersonalizadas(gestorServicios);
        cargarPaseosLacustres(gestorServicios);
        cargarRutasCulturales(gestorServicios);
        cargarToursGastronomicos(gestorServicios);
    }

    // =========================================================
    // Personal
    // =========================================================

    /**Métodos Individuales de Guardado (guardar...)Para cada tipo de entidad (como Personal, Guías, Clientes, etc.),
     existe un metodo de guardado dedicado. El flujo de estos métodos es idéntico:Crean una lista de textos (List<String>) y le añaden el encabezado correspondiente en la primera línea.
     Recorren la lista de objetos y utilizan String.join(";", ...) para concatenar todos los atributos del objeto separados por punto y coma.
     Desglosan objetos complejos internamente, como obtener el número de la clase Rut o la calle, número, comuna y región de la clase Direccion.  Envían esta lista de textos al metodo auxiliar encargado de escribir el archivo.
     */
    public void guardarPersonal(List<Personal> personas) {
        List<String> lineas = new ArrayList<>();
        lineas.add(ENCABEZADO_PERSONAL);
        for (Personal p : personas) {
            lineas.add(String.join(";",
                    p.getNombre(), String.valueOf(p.getEdad()), p.getRut().getNumero(),
                    p.getDireccion().getCalle(), p.getDireccion().getNumero(),
                    p.getDireccion().getComuna(), p.getDireccion().getRegion(),
                    p.getEmail(), p.getTelefono()
            ));
        }
        escribirLineas(RUTA_PERSONAL, lineas);
    }

    public void cargarPersonal(Gestor<Registrable> gestor) {
        List<String> lineas = leerLineas(RUTA_PERSONAL);
        for (int i = 1; i < lineas.size(); i++) {  //utilizo el ciclo for para saltar la primera línea del encabezado.
            String[] c = lineas.get(i).split(";"); //Dividen cada línea usando split(";") y verifican que la longitud del arreglo coincida con los datos esperados.
            if (c.length < 9){
                System.out.println("fila " + i + " de Personal.txt tienes menos datos ingresados de los esperados (" + c.length + " de 9), se omite.");
            continue;
        }
            try {
                Rut rut = new Rut(c[2]);
                Direccion direccion = new Direccion(c[3], c[4], c[5], c[6]);
                gestor.agregar(new Personal(c[0], parsearEntero(c[1]), rut, direccion, c[7], c[8]));
            } catch (RutInvalidoException e) {
                System.out.println("Fila " + i + " de Personal.txt con RUT inválido, se omite: " + e.getMessage());
            }
        }
    }

    // =========================================================
    // Guias
    // =========================================================

    public void guardarGuias(List<Guias> guias) {
        List<String> lineas = new ArrayList<>();
        lineas.add(ENCABEZADO_GUIAS);
        for (Guias g : guias) {
            lineas.add(String.join(";",
                    g.getNombre(), String.valueOf(g.getEdad()), g.getRut().getNumero(),
                    g.getDireccion().getCalle(), g.getDireccion().getNumero(),
                    g.getDireccion().getComuna(), g.getDireccion().getRegion(),
                    g.getEmail(), g.getTelefono(), g.getIdiomas()
            ));
        }
        escribirLineas(RUTA_GUIAS, lineas);
    }

    public void cargarGuias(Gestor<Registrable> gestor) {
        List<String> lineas = leerLineas(RUTA_GUIAS);
        for (int i = 1; i < lineas.size(); i++) {
            String[] c = lineas.get(i).split(";");
            if (c.length < 10){
                System.out.println("fila " + i + " de Guias.txt tienes menos datos ingresados de los esperados (" + c.length + " de 10), se omite.");
            continue;
        }
            try {
                Rut rut = new Rut(c[2]);
                Direccion direccion = new Direccion(c[3], c[4], c[5], c[6]);
                gestor.agregar(new Guias(c[0], parsearEntero(c[1]), rut, direccion, c[7], c[8], c[9]));
            } catch (RutInvalidoException e) {
                System.out.println("Fila " + i + " de Guias.txt con RUT inválido, se omite: " + e.getMessage());
            }
        }
    }



    // =========================================================
    // OperadorLocal
    // =========================================================

    public void guardarOperadores(List<OperadorLocal> operadores) {
        List<String> lineas = new ArrayList<>();
        lineas.add(ENCABEZADO_OPERADORES);
        for (OperadorLocal o : operadores) {
            lineas.add(String.join(";",
                    o.getNombre(), String.valueOf(o.getEdad()), o.getRut().getNumero(),
                    o.getDireccion().getCalle(), o.getDireccion().getNumero(),
                    o.getDireccion().getComuna(), o.getDireccion().getRegion(),
                    o.getEmail(), o.getTelefono(), o.getEspecialidad()
            ));
        }
        escribirLineas(RUTA_OPERADORES, lineas);
    }

    public void cargarOperadores(Gestor<Registrable> gestor) {
        List<String> lineas = leerLineas(RUTA_OPERADORES);
        for (int i = 1; i < lineas.size(); i++) {
            String[] c = lineas.get(i).split(";");
            if (c.length < 10){
                System.out.println("fila " + i + " de Operadores.txt tienes menos datos ingresados de los esperados (" + c.length + " de 10), se omite.");
            continue;
        }
            try {
                Rut rut = new Rut(c[2]);
                Direccion direccion = new Direccion(c[3], c[4], c[5], c[6]);
                gestor.agregar(new OperadorLocal(c[0], parsearEntero(c[1]), rut, direccion, c[7], c[8], c[9]));
            } catch (RutInvalidoException e) {
                System.out.println("Fila " + i + " de Operadores.txt con RUT inválido, se omite: " + e.getMessage());
            }
        }
    }


    /**
     * Reparte una lista mezclada de personal (Personal, Guias, OperadorLocal)
     * a su archivo correspondiente. Igual que con servicios: las subclases
     * van primero en el instanceof, la clase base al final.
     */
    public void guardarTodoElPersonal(List<Registrable> personal) {
        List<Guias> guias = new ArrayList<>();
        List<OperadorLocal> operadores = new ArrayList<>();
        List<Personal> genericos = new ArrayList<>();

        for (Registrable r : personal) {
            if (r instanceof Guias g) {
                guias.add(g);
            } else if (r instanceof OperadorLocal o) {
                operadores.add(o);
            } else if (r instanceof Personal p) {
                genericos.add(p);
            }
        }
        guardarGuias(guias);
        guardarOperadores(operadores);
        guardarPersonal(genericos);
    }

    public void cargarTodoElPersonal(Gestor<Registrable> gestor) {
        cargarPersonal(gestor);
        cargarGuias(gestor);
        cargarOperadores(gestor);
    }

    // =========================================================
    // ColaboradoresExternos
    // =========================================================

    public void guardarColaboradoresExternos(List<ColaboradoresExternos> colaboradores) {
        List<String> lineas = new ArrayList<>();
        lineas.add(ENCABEZADO_COLABORADORES_EXTERNOS);
        for (ColaboradoresExternos c : colaboradores) {
            lineas.add(String.join(";",
                    c.getNombreEmpresa(), c.getRepresentante(), c.getRut().getNumero(),
                    c.getEmail(), c.getTelefono(),
                    c.getDireccion().getCalle(), c.getDireccion().getNumero(),
                    c.getDireccion().getComuna(), c.getDireccion().getRegion()
            ));
        }
        escribirLineas(RUTA_COLABORADORES_EXTERNOS, lineas);
    }

    public void cargarColaboradoresExternos(Gestor<Registrable> gestor) {
        List<String> lineas = leerLineas(RUTA_COLABORADORES_EXTERNOS);
        for (int i = 1; i < lineas.size(); i++) {
            String[] c = lineas.get(i).split(";");
            if (c.length < 9){
                System.out.println("fila " + i + " de ColaboladoresExternos.txt tienes menos datos ingresados de los esperados (" + c.length + " de 9), se omite.");
            continue;
        }
            try {
                Rut rut = new Rut(c[2]);
                Direccion direccion = new Direccion(c[5], c[6], c[7], c[8]);
                gestor.agregar(new ColaboradoresExternos(c[0], c[1], rut, c[3], c[4], direccion));
            } catch (RutInvalidoException e) {
                System.out.println("Fila " + i + " de ColaboradoresExternos.txt con RUT inválido, se omite: " + e.getMessage());
            }
        }
    }


    // =========================================================
    // Alojamientos
    // =========================================================

    public void guardarAlojamientos(List<Alojamientos> alojamientos) {
        List<String> lineas = new ArrayList<>();
        lineas.add(ENCABEZADO_ALOJAMIENTOS);
        for (Alojamientos a : alojamientos) {
            lineas.add(String.join(";",
                    a.getNombreEmpresa(), a.getRepresentante(), a.getRut().getNumero(),
                    a.getEmail(), a.getTelefono(),
                    a.getDireccion().getCalle(), a.getDireccion().getNumero(),
                    a.getDireccion().getComuna(), a.getDireccion().getRegion(),
                    String.valueOf(a.getPrecioPorNoche())
            ));
        }
        escribirLineas(RUTA_ALOJAMIENTOS, lineas);
    }

    public void cargarAlojamientos(Gestor<Registrable> gestor) {
        List<String> lineas = leerLineas(RUTA_ALOJAMIENTOS);
        for (int i = 1; i < lineas.size(); i++) {
            String[] c = lineas.get(i).split(";");
            if (c.length < 10){
                System.out.println("fila " + i + " de Alojamientos.txt tienes menos datos ingresados de los esperados (" + c.length + " de 10), se omite.");
            continue;
        }
            try {
                Rut rut = new Rut(c[2]);
                Direccion direccion = new Direccion(c[5], c[6], c[7], c[8]);
                gestor.agregar(new Alojamientos(c[0], c[1], rut, c[3], c[4], direccion, parsearEntero(c[9])));
            } catch (RutInvalidoException e) {
                System.out.println("Fila " + i + " de Alojamientos.txt con RUT inválido, se omite: " + e.getMessage());
            }
        }
    }

    // =========================================================
    // Proveedores
    // =========================================================

    public void guardarProveedores(List<Proveedores> proveedores) {
        List<String> lineas = new ArrayList<>();
        lineas.add(ENCABEZADO_PROVEEDORES);
        for (Proveedores p : proveedores) {
            lineas.add(String.join(";",
                    p.getNombreEmpresa(), p.getRepresentante(), p.getRut().getNumero(),
                    p.getEmail(), p.getTelefono(),
                    p.getDireccion().getCalle(), p.getDireccion().getNumero(),
                    p.getDireccion().getComuna(), p.getDireccion().getRegion(),
                    p.getServicio()
            ));
        }
        escribirLineas(RUTA_PROVEEDORES, lineas);
    }

    public void cargarProveedores(Gestor<Registrable> gestor) {
        List<String> lineas = leerLineas(RUTA_PROVEEDORES);
        for (int i = 1; i < lineas.size(); i++) {
            String[] c = lineas.get(i).split(";");
            if (c.length < 10){
                System.out.println("fila " + i + " de Proveedores.txt tienes menos datos ingresados de los esperados (" + c.length + " de 10), se omite.");
            continue;
        }
            try {
                Rut rut = new Rut(c[2]);
                Direccion direccion = new Direccion(c[5], c[6], c[7], c[8]);
                gestor.agregar(new Proveedores(c[0], c[1], rut, c[3], c[4], direccion, c[9]));
            } catch (RutInvalidoException e) {
                System.out.println("Fila " + i + " de Proveedores.txt con RUT inválido, se omite: " + e.getMessage());
            }
        }
    }

    /**
     * Reparte una lista mezclada de contratistas (ColaboradoresExternos,
     * Alojamientos, Proveedores) a su archivo correspondiente.
     */
    public void guardarTodosLosContratistas(List<Registrable> contratistas) {
        List<Alojamientos> alojamientos = new ArrayList<>();
        List<Proveedores> proveedores = new ArrayList<>();
        List<ColaboradoresExternos> genericos = new ArrayList<>();

        for (Registrable r : contratistas) {
            if (r instanceof Alojamientos a) {
                alojamientos.add(a);
            } else if (r instanceof Proveedores p) {
                proveedores.add(p);
            } else if (r instanceof ColaboradoresExternos c) {
                genericos.add(c);
            }
        }
        guardarAlojamientos(alojamientos);
        guardarProveedores(proveedores);
        guardarColaboradoresExternos(genericos);
    }

    public void cargarTodosLosContratistas(Gestor<Registrable> gestor) {
        cargarColaboradoresExternos(gestor);
        cargarAlojamientos(gestor);
        cargarProveedores(gestor);
    }

    // =========================================================
    // Cliente
    // =========================================================

    public void guardarClientes(List<Cliente> clientes) {
        List<String> lineas = new ArrayList<>();
        lineas.add(ENCABEZADO_CLIENTES);
        for (Cliente c : clientes) {
            lineas.add(String.join(";",
                    c.getNombre(), String.valueOf(c.getEdad()), c.getRut().getNumero(),
                    c.getDireccion().getCalle(), c.getDireccion().getNumero(),
                    c.getDireccion().getComuna(), c.getDireccion().getRegion(),
                    c.getEmail(), c.getTelefono(), c.getNumeroDeCliente()
            ));
        }
        escribirLineas(RUTA_DATOS_CLIENTES, lineas);
    }

    public void cargarClientes(Gestor<Registrable> gestor) {
        List<String> lineas = leerLineas(RUTA_DATOS_CLIENTES);
        for (int i = 1; i < lineas.size(); i++) {
            String[] c = lineas.get(i).split(";");
            if (c.length < 10){
                System.out.println("fila " + i + " de datosClientes.txt tienes menos datos ingresados de los esperados (" + c.length + " de 10), se omite.");
            continue;
        }
            try {
                Rut rut = new Rut(c[2]);
                Direccion direccion = new Direccion(c[3], c[4], c[5], c[6]);
                gestor.agregar(new Cliente(c[0], parsearEntero(c[1]), rut, direccion, c[7], c[8], c[9]));
            } catch (RutInvalidoException e) {
                System.out.println("Fila " + i + " de datosClientes.txt con RUT inválido, se omite: " + e.getMessage());
            }
        }
    }

    // =========================================================
    // Servicios turísticos
    // =========================================================



    public void guardarExcursionesPersonalizadas(List<ExcursionPersonalizada> excursiones) {
        List<String> lineas = new ArrayList<>();
        lineas.add(ENCABEZADO_EXCURSION_PERSONALIZADA);
        for (ExcursionPersonalizada e : excursiones) {
            lineas.add(String.join(";",
                    e.getTipoDeActividad(),
                    e.getNombre(),
                    String.valueOf(e.getDuracion()),
                    String.valueOf(e.getPrecio())
            ));
        }
        escribirLineas(RUTA_EXCURSION_PERSONALIZADAS, lineas);
    }

    public void cargarExcursionesPersonalizadas(Gestor<Registrable> gestor) {
        List<String> lineas = leerLineas(RUTA_EXCURSION_PERSONALIZADAS);
        for (int i = 1; i < lineas.size(); i++) {
            String[] c = lineas.get(i).split(";");
            if (c.length < 4) {
                System.out.println("fila " + i + " de ExcursionesPersonalizadas.txt tienes menos datos ingresados de los esperados (" + c.length + " de 4), se omite.");
                continue;
            }
            gestor.agregar(new ExcursionPersonalizada(
                    c[0], c[1], parsearEntero(c[2]), parsearEntero(c[3])
            ));
        }
    }

    public void guardarPaseosLacustres(List<PaseosLacustres> paseosLacustres) {
        List<String> lineas = new ArrayList<>();
        lineas.add(ENCABEZADO_PASEOS_LACUSTRES);
        for (PaseosLacustres p : paseosLacustres) {
            lineas.add(String.join(";",
                    p.getTipoDeActividad(),
                    p.getNombre(),
                    String.valueOf(p.getDuracion()),
                    String.valueOf(p.getPrecio()),
                    p.getTipoDeNavegacion()
            ));
        }
        escribirLineas(RUTA_PASEOS_LACUSTRES, lineas);
    }

    public void cargarPaseosLacustres(Gestor<Registrable> gestor) {
        List<String> lineas = leerLineas(RUTA_PASEOS_LACUSTRES);
        for (int i = 1; i < lineas.size(); i++) {
            String[] c = lineas.get(i).split(";");
            if (c.length < 5){
                System.out.println("fila " + i + " de PaseosLacustres.txt tienes menos datos ingresados de los esperados (" + c.length + " de 5), se omite.");
            continue;
        }
            gestor.agregar(new PaseosLacustres(
                    c[0], c[1], parsearEntero(c[2]), parsearEntero(c[3]), c[4]
            ));
        }
    }

    public void guardarRutasCulturales(List<RutasCulturales> ruta) {
        List<String> lineas = new ArrayList<>();
        lineas.add(ENCABEZADO_RUTAS_CULTURALES);
        for (RutasCulturales r : ruta) {
            lineas.add(String.join(";",
                    r.getTipoDeActividad(),
                    r.getNombre(),
                    String.valueOf(r.getDuracion()),
                    String.valueOf(r.getPrecio()),
                    String.valueOf(r.getNumeroDeParadas())
            ));
        }
        escribirLineas(RUTA_RUTAS_CULTURALES, lineas);
    }

    public void cargarRutasCulturales(Gestor<Registrable> gestor) {
        List<String> lineas = leerLineas(RUTA_RUTAS_CULTURALES);
        for (int i = 1; i < lineas.size(); i++) {
            String[] c = lineas.get(i).split(";");
            if (c.length < 5){
                System.out.println("fila " + i + " de RutasCulturales.txt tienes menos datos ingresados de los esperados (" + c.length + " de 5), se omite.");
            continue;
        }
            gestor.agregar(new RutasCulturales(
                    c[0], c[1], parsearEntero(c[2]), parsearEntero(c[3]), parsearEntero(c[4])
            ));
        }
    }

    public void guardarToursGastronomicos(List<ToursGastronomicos> tours) {
        List<String> lineas = new ArrayList<>();
        lineas.add(ENCABEZADO_TOURS_GASTRONOMICOS);
        for (ToursGastronomicos t : tours) {
            lineas.add(String.join(";",
                    t.getTipoDeActividad(),
                    t.getNombre(),
                    String.valueOf(t.getDuracion()),
                    String.valueOf(t.getPrecio()),
                    t.getTipoDeTransporte()
            ));
        }
        escribirLineas(RUTA_TOURS_GASTRONOMICOS, lineas);
    }

    public void cargarToursGastronomicos(Gestor<Registrable> gestor) {
        List<String> lineas = leerLineas(RUTA_TOURS_GASTRONOMICOS);
        for (int i = 1; i < lineas.size(); i++) {
            String[] c = lineas.get(i).split(";");
            if (c.length < 5){
                System.out.println("fila " + i + " de ToursGastronimicos.txt tienes menos datos ingresados de los esperados (" + c.length + " de 5), se omite.");
            continue;
        }
            gestor.agregar(new ToursGastronomicos(
                    c[0], c[1], parsearEntero(c[2]), parsearEntero(c[3]), c[4]
            ));
        }
    }


    //clases ayudantes

    private int parsearEntero(String texto) {
        String limpio = texto == null ? "" : texto.trim().replace(".", "");
        return limpio.isEmpty() ? 0 : Integer.parseInt(limpio);
    }

    private void escribirLineas(String ruta, List<String> lineas) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta))) {
            for (String linea : lineas) {
                bw.write(linea);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error al guardar " + ruta + ": " + e.getMessage());
        }
    }

    private List<String> leerLineas(String ruta) {
        List<String> lineas = new ArrayList<>();
        File archivo = new File(ruta);
        if (!archivo.exists()) return lineas; // primera vez: aún no existe, lista vacía

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                lineas.add(linea);
            }
        } catch (IOException e) {
            System.out.println("Error al cargar " + ruta + ": " + e.getMessage());
        }
        return lineas;
    }







}


