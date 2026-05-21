package es.upm.fis2026.presentacion;

import es.upm.fis2026.presentacion.comandos.*;

/**
 * Implementación concreta de la fábrica parametrizada de comandos.
 * Crea y devuelve comandos según el tipo solicitado.
 * Implementa el patrón Factory Method para la creación de objetos comando.
 */
public class FabricanteComandos implements FabricanteComandosParametrizada {

    /**
     * Obtiene un comando según el tipo especificado.
     *
     * @param tipo Tipo de comando a crear (valor del enum CommandNames)
     * @return Comando correspondiente al tipo solicitado, o null si no existe
     */
    @Override
    public ICommand getComando(CommandNames tipo) {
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