package es.upm.fis2026.presentacion;

public enum CommandNames {
    LOGIN("login", " Uso: login correo,contrasenia"),
    CREATE_ADMIN("addAdministrador", " Uso: addAdministrador nick,nombre,correo,contrasenia,telefonoCorporativo"),
    CREATE_INSTRUCTOR("addInstructor", " Uso: addInstructor nick,nombre,correo,contrasenia,dni,iban"),
    CREATE_PERSONAL("addPersonal", " Uso: addPersonal nick,nombre,correo,contrasenia,dni,tarjeta,antiguedad"),
    CREATE_EXTERNO("addExterno", " Uso: addExterno nick,nombre,correo,contrasenia,dni,tarjeta"),
    CREATE_ESTUDIANTE("addEstudiante", " Uso: addEstudiante nick,nombre,correo,contrasenia,dni,tarjeta,matricula"),
    EXIT("exit", " Uso: exit"),
    HELP("help", " Uso: help");


    private final String comando;
    private final String uso;

    CommandNames (String comando, String uso) {
        this.comando = comando;
        this.uso = uso;
    }

    public static CommandNames fromValue(String value) {
        for (CommandNames command : CommandNames.values()) {
            if (command.getComando().equalsIgnoreCase(value)) {
                return command;
            }
        }
        throw new UnsupportedOperationException("Comando '" + value + "' no existe.");
    }

    public String getComando() {
        return this.comando;
    }

    public String getUso() {
        return this.uso;
    }

}

