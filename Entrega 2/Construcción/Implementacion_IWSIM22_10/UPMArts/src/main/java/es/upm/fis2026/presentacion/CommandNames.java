package es.upm.fis2026.presentacion;

public enum CommandNames {
    LOGIN("login"),
    CREATE_ADMIN("addAdministrador"),
    CREATE_INSTRUCTOR("addInstructor"),
    CREATE_PERSONAL("addPersonal"),
    CREATE_EXTERNO("addExterno"),
    CREATE_ESTUDIANTE("addEstudiante"),
    EXIT("exit"),
    HELP("help");


    private final String comando;

    CommandNames (String comando) {
        this.comando = comando;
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

}

