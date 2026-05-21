package es.upm.fis2026.presentacion;

/**
 * Enumeración que define todos los comandos disponibles en la interfaz de usuario.
 * Cada comando tiene su representación textual y un mensaje de uso/ayuda.
 */
public enum CommandNames {

    /** Comando para iniciar sesión */
    LOGIN("login", " Uso: login correo,contrasenia"),

    /** Comando para crear un nuevo administrador */
    CREATE_ADMIN("addAdministrador", " Uso: addAdministrador nick,nombre,correo,contrasenia,telefonoCorporativo"),

    /** Comando para crear un nuevo instructor */
    CREATE_INSTRUCTOR("addInstructor", " Uso: addInstructor nick,nombre,correo,contrasenia,dni,iban"),

    /** Comando para crear nuevo personal */
    CREATE_PERSONAL("addPersonal", " Uso: addPersonal nick,nombre,correo,contrasenia,dni,tarjeta,antiguedad"),

    /** Comando para crear un nuevo usuario externo */
    CREATE_EXTERNO("addExterno", " Uso: addExterno nick,nombre,correo,contrasenia,dni,tarjeta"),

    /** Comando para crear un nuevo estudiante */
    CREATE_ESTUDIANTE("addEstudiante", " Uso: addEstudiante nick,nombre,correo,contrasenia,dni,tarjeta,matricula"),

    /** Comando para salir del sistema */
    EXIT("exit", " Uso: exit"),

    /** Comando para mostrar la ayuda con todos los comandos disponibles */
    HELP("help", " Uso: help");

    /** Representación textual del comando */
    private final String comando;

    /** Mensaje de uso/ayuda para el comando */
    private final String uso;

    /**
     * Constructor del enum CommandNames.
     *
     * @param comando Representación textual del comando
     * @param uso Mensaje de ayuda que muestra cómo usar el comando
     */
    CommandNames(String comando, String uso) {
        this.comando = comando;
        this.uso = uso;
    }

    /**
     * Convierte un String en su correspondiente valor del enum.
     *
     * @param value String que representa el comando
     * @return CommandNames correspondiente al valor proporcionado
     * @throws UnsupportedOperationException si el comando no existe
     */
    public static CommandNames fromValue(String value) {
        for (CommandNames command : CommandNames.values()) {
            if (command.getComando().equalsIgnoreCase(value)) {
                return command;
            }
        }
        throw new UnsupportedOperationException("Comando '" + value + "' no existe.");
    }

    /**
     * Obtiene la representación textual del comando.
     *
     * @return String que representa el comando
     */
    public String getComando() {
        return this.comando;
    }

    /**
     * Obtiene el mensaje de uso/ayuda del comando.
     *
     * @return String con el formato de uso del comando
     */
    public String getUso() {
        return this.uso;
    }
}