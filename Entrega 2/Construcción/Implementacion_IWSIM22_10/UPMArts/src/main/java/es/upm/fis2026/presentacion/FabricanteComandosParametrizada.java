package es.upm.fis2026.presentacion;

/**
 * Interfaz que define el contrato para una fábrica parametrizada de comandos.
 * Implementa el patrón Abstract Factory para la creación de comandos.
 */
public interface FabricanteComandosParametrizada {

    /**
     * Obtiene un comando según el tipo especificado.
     *
     * @param tipo Tipo de comando a crear (valor del enum CommandNames)
     * @return Comando correspondiente al tipo solicitado
     */
    ICommand getComando(CommandNames tipo);

}