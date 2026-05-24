package es.upm.fis2026.sistema;

import es.upm.fis2026.negocio.UserManagerFactory;
import es.upm.fis2026.negocio.model.*;
import es.upm.fis2026.negocio.repositorio.*;
import es.upm.fis2026.presentacion.*;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;

/**
 * Clase principal del sistema UPM Arts.
 * Los datos se cargan al iniciar y se guardan solo al salir.
 * Además, valida que el correo sea único en todo el sistema.
 */
public class Sistema {

    /** Repositorio para gestionar administradores */
    private final IListaAdministradores controllerAdministrador;

    /** Repositorio para gestionar instructores */
    private final IListaInstructor controllerInstructor;

    /** Repositorio para gestionar estudiantes */
    private final IListaEstudiante controllerEstudiante;

    /** Repositorio para gestionar personal */
    private final IListaPersonal controllerPersonal;

    /** Repositorio para gestionar usuarios externos */
    private final IListaExterno controllerExterno;

    /** GUI para mostrar información de instructores */
    private final GUIInstructor guiInstructor;

    /** GUI para mostrar información de administradores */
    private final GUIAdministrador guiAdministrador;

    /** GUI para mostrar información de personal */
    private final GUIPersonal guiPersonal;

    /** GUI para mostrar información de estudiantes */
    private final GUIEstudiante guiEstudiante;

    /** GUI para mostrar información de usuarios externos */
    private final GUIExterno guiExterno;

    /** Fábrica para crear usuarios según su tipo */
    private final UserManagerFactory userManagerFactory;

    /**
     * Constructor por defecto.
     * Inicializa todos los repositorios, interfaces gráficas y la fábrica de usuarios.
     * Además, carga los datos persistidos de ejecuciones anteriores automáticamente.
     */
    public Sistema() {
        // 1. Inicializar controladores (listas vacías en memoria)
        this.controllerAdministrador = new ListaAdministradores();
        this.controllerPersonal = new ListaPersonal();
        this.controllerInstructor = new ListaInstructor();
        this.controllerEstudiante = new ListaEstudiante();
        this.controllerExterno = new ListaExterno();

        // 2. Cargar datos existentes desde los ficheros CSV
        // IMPORTANTE: Esto ocurre automáticamente al iniciar, sin intervención del usuario
        cargarDatosPersistidos();

        // 3. Inicializar las interfaces gráficas para mostrar información
        this.guiInstructor = new GUIInstructor();
        this.guiAdministrador = new GUIAdministrador();
        this.guiPersonal = new GUIPersonal();
        this.guiExterno = new GUIExterno();
        this.guiEstudiante = new GUIEstudiante();

        // 4. Inicializar la fábrica que crea usuarios a partir de cadenas CSV
        this.userManagerFactory = new UserManagerFactory();
    }

    /**
     * Carga automáticamente todos los datos desde los ficheros CSV al iniciar.
     *
     * Si un fichero no existe (primera ejecución), simplemente se ignora.
     */
    private void cargarDatosPersistidos() {
        // Cargar administradores desde "Administrador"
        try (FileReader fr = new FileReader("Administrador")) {
            controllerAdministrador.cargar(fr);
        } catch (FileNotFoundException e) {
            // Primera ejecución, aún no hay datos
        } catch (Exception e) {
            System.out.println("[WARN] Error al cargar administradores: " + e.getMessage());
        }

        // Cargar estudiantes desde "Estudiante"
        try (FileReader fr = new FileReader("Estudiante")) {
            controllerEstudiante.cargar(fr);
        } catch (FileNotFoundException e) {
            // Primera ejecución
        } catch (Exception e) {
            System.out.println("[WARN] Error al cargar estudiantes: " + e.getMessage());
        }

        // Cargar instructores desde "Instructor"
        try (FileReader fr = new FileReader("Instructor")) {
            controllerInstructor.cargar(fr);
        } catch (FileNotFoundException e) {
            // Primera ejecución
        } catch (Exception e) {
            System.out.println("[WARN] Error al cargar instructores: " + e.getMessage());
        }

        // Cargar personal desde "Personal"
        try (FileReader fr = new FileReader("Personal")) {
            controllerPersonal.cargar(fr);
        } catch (FileNotFoundException e) {
            // Primera ejecución
        } catch (Exception e) {
            System.out.println("[WARN] Error al cargar personal: " + e.getMessage());
        }

        // Cargar externos desde "Externo"
        try (FileReader fr = new FileReader("Externo")) {
            controllerExterno.cargar(fr);
        } catch (FileNotFoundException e) {
            // Primera ejecución
        } catch (Exception e) {
            System.out.println("[WARN] Error al cargar externos: " + e.getMessage());
        }
    }

    /**
     * Verifica si un correo ya existe.
     * Busca en todos los repositorios (administradores, estudiantes, instructores, personal, externos).
     *
     * @param correo Correo a verificar
     * @return true si el correo ya existe en algún tipo de usuario, false si es único
     */
    private boolean existeCorreo(String correo) {
        // Verificar en administradores
        try {
            controllerAdministrador.getAdministrador(correo);
            return true;
        } catch (IllegalArgumentException e) {
            // No existe, continuar con el siguiente tipo
        }

        // Verificar en estudiantes
        try {
            controllerEstudiante.getEstudiante(correo);
            return true;
        } catch (RuntimeException e) {
            // No existe, continuar
        }

        // Verificar en instructores
        try {
            controllerInstructor.getInstructor(correo);
            return true;
        } catch (IllegalArgumentException e) {
            // No existe, continuar
        }

        // Verificar en personal
        try {
            controllerPersonal.getPersonal(correo);
            return true;
        } catch (IllegalArgumentException e) {
            // No existe, continuar
        }

        // Verificar en externos
        try {
            controllerExterno.getExterno(correo);
            return true;
        } catch (IllegalArgumentException e) {
            // No existe
        }

        return false;  // El correo no existe en ningún repositorio
    }

    /**
     * Extrae el correo de una cadena de parámetros CSV.
     * El correo es el TERCER campo en todos los formatos de usuario.
     *
     * @param parametros Cadena CSV (ej: "nick,nombre,correo,contrasenia,...")
     * @return El correo (tercer campo), o null si no hay suficientes campos
     */
    private String extraerCorreo(String parametros) {
        String[] partes = parametros.split(",");
        if (partes.length >= 3) {
            return partes[2].trim();  // El correo está en la posición 2 (tercer campo)
        }
        return null;
    }

    /**
     * Guarda TODOS los datos en sus respectivos ficheros CSV.
     * Se llama SOLO al salir del sistema (comando exit), no en cada alta.
     *
     * Esto mejora el rendimiento y sigue el patrón de aplicaciones profesionales.
     */
    public void guardarTodosLosDatos() {
        try {
            controllerAdministrador.grabar(new FileWriter("Administrador"));
            controllerEstudiante.grabar(new FileWriter("Estudiante"));
            controllerInstructor.grabar(new FileWriter("Instructor"));
            controllerPersonal.grabar(new FileWriter("Personal"));
            controllerExterno.grabar(new FileWriter("Externo"));
            System.out.println("[INFO] Datos guardados correctamente.");
        } catch (Exception e) {
            System.out.println("[ERROR] No se pudieron guardar los datos: " + e.getMessage());
        }
    }

    /**
     * Inicia el sistema y ejecuta la interfaz de usuario por consola.
     */
    public void start() {
        GUISistema guiSistema = new GUISistema(this);
        guiSistema.runCommands();
    }

    /**
     * Da de alta un instructor.
     * SOLO guarda en memoria (NO en disco). El guardado se hace al salir.
     * Verifica que el correo sea único en todo el sistema.
     *
     * @param parametros Cadena CSV con los datos del instructor
     * @return true si el registro fue exitoso, false en caso contrario
     */
    public boolean darAltaInstructor(String parametros) {
        // VALIDACIÓN 1: Verificar que el correo no exista ya
        String correo = extraerCorreo(parametros);
        if (correo != null && existeCorreo(correo)) {
            System.out.println("Error: El correo '" + correo + "' ya existe en el sistema.");
            return false;
        }

        // VALIDACIÓN 2: Intentar crear el instructor
        try {
            IInstructor nuevoInstructor = (IInstructor) userManagerFactory.creadorUsuario("Instructor", parametros);
            controllerInstructor.aniadirInstructor(nuevoInstructor);
            guiInstructor.mostrarInformacion(nuevoInstructor);  // Mostrar datos creados
            return true;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Faltan datos. Se esperaban 6 campos.");
            return false;
        } catch (Exception e) {
            System.out.println("Error interno: " + e.getMessage());
            return false;
        }
    }

    /**
     * Realiza el inicio de sesión de un usuario.
     * Busca en el repositorio correspondiente según el dominio del correo.
     *
     * @param parametros Cadena con "correo,contrasenia"
     * @return true si las credenciales son correctas, false en caso contrario
     */
    public boolean logging(String parametros) {
        if (parametros == null || parametros.trim().isEmpty()) {
            System.out.println("Error: Debes introducir correo y contraseña.");
            return false;
        }

        String[] partes = parametros.split(",");
        if (partes.length != 2) {
            System.out.println("Error: Formato incorrecto. Uso: login correo,contrasenia");
            return false;
        }

        String correo = partes[0].trim();
        String contrasenia = partes[1].trim();

        return autenticar(correo, contrasenia);
    }

    private boolean autenticar(String correo, String contrasenia) {
        String contraseniaAlmacenada = obtenerContrasenia(correo);
        if (contraseniaAlmacenada == null) return false;
        return contraseniaAlmacenada.equals(contrasenia);
    }

    private String obtenerContrasenia(String correo) {
        try {
            if (correo.endsWith("@alumnos.upm.es")) {
                return controllerEstudiante.getEstudiante(correo).getContrasenia();
            } else if (correo.endsWith("@upm.es")) {
                return controllerPersonal.getPersonal(correo).getContrasenia();
            } else if (correo.endsWith("@instructor.es")) {
                return controllerInstructor.getInstructor(correo).getContrasenia();
            } else if (correo.endsWith("@administrador.es")) {
                return controllerAdministrador.getAdministrador(correo).getContrasenia();
            } else {
                return controllerExterno.getExterno(correo).getContrasenia();
            }
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    /**
     * Da de alta personal.
     * SOLO guarda en memoria (NO en disco). El guardado se hace al salir.
     * Verifica que el correo sea único en todo el sistema.
     *
     * @param parametros Cadena CSV con los datos del personal
     * @return true si el registro fue exitoso, false en caso contrario
     */
    public boolean altaPersonal(String parametros) {
        // Verificar correo único
        String correo = extraerCorreo(parametros);
        if (correo != null && existeCorreo(correo)) {
            System.out.println("Error: El correo '" + correo + "' ya existe en el sistema.");
            return false;
        }

        try {
            IPersonal nuevoPersonal = (IPersonal) userManagerFactory.creadorUsuario("Personal", parametros);
            controllerPersonal.aniadirPersonal(nuevoPersonal);
            guiPersonal.mostrarpersonal(nuevoPersonal);
            return true;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Faltan datos. Se esperaban 7 campos.");
            return false;
        } catch (Exception e) {
            System.out.println("Error interno: " + e.getMessage());
            return false;
        }
    }

    /**
     * Da de alta usuario externo.
     * SOLO guarda en memoria (NO en disco). El guardado se hace al salir.
     * Verifica que el correo sea único en todo el sistema.
     *
     * @param parametros Cadena CSV con los datos del usuario externo
     * @return true si el registro fue exitoso, false en caso contrario
     */
    public boolean altaExterno(String parametros) {
        // Verificar correo único
        String correo = extraerCorreo(parametros);
        if (correo != null && existeCorreo(correo)) {
            System.out.println("Error: El correo '" + correo + "' ya existe en el sistema.");
            return false;
        }

        try {
            IExterno nuevoExterno = (IExterno) userManagerFactory.creadorUsuario("Externo", parametros);
            controllerExterno.aniadirExterno(nuevoExterno);
            guiExterno.mostrarExterno(nuevoExterno);
            return true;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Faltan datos. Se esperaban 6 campos.");
            return false;
        } catch (Exception e) {
            System.out.println("Error interno: " + e.getMessage());
            return false;
        }
    }

    /**
     * Da de alta administrador.
     * SOLO guarda en memoria (NO en disco). El guardado se hace al salir.
     * Verifica que el correo sea único en todo el sistema.
     *
     * @param parametros Cadena CSV con los datos del administrador
     * @return true si el registro fue exitoso, false en caso contrario
     */
    public boolean altaAdministrador(String parametros) {
        // Verificar correo único
        String correo = extraerCorreo(parametros);
        if (correo != null && existeCorreo(correo)) {
            System.out.println("Error: El correo '" + correo + "' ya existe en el sistema.");
            return false;
        }

        try {
            IAdministrador nuevoAdministrador = (IAdministrador) userManagerFactory.creadorUsuario("Administrador", parametros);
            controllerAdministrador.aniadirAdministrador(nuevoAdministrador);
            guiAdministrador.mostrarInformacion(nuevoAdministrador);
            return true;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Faltan datos. Se esperaban 5 campos.");
            return false;
        } catch (Exception e) {
            System.out.println("Error interno: " + e.getMessage());
            return false;
        }
    }

    /**
     * Da de alta estudiante.
     * SOLO guarda en memoria (NO en disco). El guardado se hace al salir.
     * Verifica que el correo sea único en todo el sistema.
     *
     * @param parametros Cadena CSV con los datos del estudiante
     * @return true si el registro fue exitoso, false en caso contrario
     */
    public boolean altaEstudiante(String parametros) {
        // Verificar correo único
        String correo = extraerCorreo(parametros);
        if (correo != null && existeCorreo(correo)) {
            System.out.println("Error: El correo '" + correo + "' ya existe en el sistema.");
            return false;
        }

        try {
            IEstudiante nuevoEstudiante = (IEstudiante) userManagerFactory.creadorUsuario("Estudiante", parametros);
            controllerEstudiante.aniadirEstudiante(nuevoEstudiante);
            guiEstudiante.mostrarEstudiante(nuevoEstudiante);
            return true;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Faltan datos. Se esperaban 7 campos.");
            return false;
        } catch (Exception e) {
            System.out.println("Error interno: " + e.getMessage());
            return false;
        }
    }
}