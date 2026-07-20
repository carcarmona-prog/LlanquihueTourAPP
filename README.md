👤 Autor del proyecto:

Carlos Estivens Carmona Barreto

Carrera:

Analista Programador Computacional.

Sede: Duoc uc sede online

📘 Descripción general del sistema LlanquihueTourApp: Diseñamos un programa para la empresa dedicada al rubro turístico Llanquihue tour, implementando técnicas que mejoren la gestion interna de los multiples datos y elementos que deben dominar, siempre pensando en el crecimiento del sistema. Creamos una base sólida implementando distintas técnicas de POO, para lograr un programa con estructura modular, demostrando el buen uso de la implementación que presta dicha forma de programar.  

1- Encapsulamiento de clases.

2- Herencia de clases.

3- Poliformismo.

4- Lectura y escritura de texto plano.

5- Excepciones personalizadas.

6- Separación de estructura.

7- Uso de Instanceof.

Estructura del programa:

📁ArchivosDeTexto         # Archivos de texto planos
├──ClientesTxt
         ├── datosClientes.txt
├──ContratistasTxt
         ├── Alojamientos.txt
         ├── ColaboladoresExternos.txt
         ├── Proveedores.txt
├──PersonalTxt
         ├──personal.txt
         ├──Operadores.txt
         ├─Guias.txt
├──ServiciosTxt
          ├──ExcursionesPersonalizadas.txt
          ├──PaseosLacustres.txt
          ├──RutasCulturales.txt
          ├──ToursGastronomicos.txt

📁 src/
├── ui/                      # Clase principal con el método main
│   └── Main.java

├── model/                   # Clases de dominio
│   ├── clientes/
│   │   └── Cliente.java
│   ├── comun/
│   │   ├── Direccion.java
│   │   └── Rut.java
│   ├── contratistas/
│   │   ├── Alojamientos/
│   │   ├── ColaboradoresExternos/
│   │   └── Proveedores/
│   ├── personal/
│   │   ├── Guias/
│   │   ├── OperadorLocal/
│   │   └── Personal/
│   └── serviciosTours/
│       ├── ExcursionPersonalizada/
│       ├── PaseosLacustres/
│       ├── RutasCulturales/
│       └── ToursGastronomicos/

├── data/                    # Clases de datos
│   ├── Gestor.java
│   └── GestorDatos.java

├── interfaces/              # Interfaces y contratos
│   ├── ContratoGestor.java
│   ├── Mostrable.java
│   ├── Persistencia.java
│   └── Registrable.java

├── util/                    # Utilidades
│   └── RutInvalidoException.java

├── resources/               # Archivos de texto
│   ├── ClientesTxt/
│   │   └── datosClientes.txt
│   ├── ContratistasTxt/
│   │   ├── Alojamientos.txt
│   │   ├── ColaboladoresExternos.txt
│   │   └── Proveedores.txt
│   ├── PersonalTxt/
│   │   ├── Guias.txt
│   │   ├── Operadores.txt
│   │   └── personal.txt
│   └── ServiciosTxt/
│       ├── ExcursionesPersonalizadas.txt
│       ├── PaseosLacustres.txt
│       ├── RutasCulturales.txt
│       └── ToursGastronomicos.txt


⚙️ Instrucciones para clonar y ejecutar el proyecto Clona el repositorio desde GitHub: git clone: https://github.com/carcarmona-prog/LlanquihueTourAPP.git Abre el proyecto en IntelliJ IDEA.

Ejecuta el archivo Main.java desde el paquete ui.

Sigue las instrucciones en consola o en la interfaz gráfica (si corresponde).

Repositorio GitHub: https://github.com/carcarmona-prog/LlanquihueTourAPP.git  Fecha de entrega: 19/07/2026
