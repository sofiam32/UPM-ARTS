package es.upm.fis2026.presentacion;

public class FabricanteComandos implements FabricanteComandosParametrizada{

    @Override
    public ICommand getComando (CommandNames tipo) {
        switch (tipo) {
            case LOGIN:
                return new ComandoLogin(); // Crea y devuelve el objeto responsable del Login.
            case CREATE_ADMIN:
                return new ComandoAddAdministrador(); // Crea y devuelve el objeto responsable de añadir Admin.
            case CREATE_INSTRUCTOR:
                return new ComandoAddInstructor();
            case CREATE_PERSONAL:
                return new ComandoAddPersonal();
            case CREATE_EXTERNO:
                return new ComandoAddExterno();
            case CREATE_ESTUDIANTE:
                return new ComandoAddEstudiante();
            case HELP:
                return new ComandoHelp();
            default:
                return null; // Si por algún motivo no coincide, devuelve null.
        }
    }
}
