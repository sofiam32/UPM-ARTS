package es.upm.fis2026.presentacion;

import es.upm.fis2026.sistema.Sistema;

/**
 * Interfaz que define el contrato para los comandos ejecutables en la interfaz de usuario.
 * Implementa el patrón Command para encapsular solicitudes como objetos.
 */
public interface ICommand {

    /**
     * Ejecuta el comando con los parámetros proporcionados.
     *
     * @param parametros Cadena con los parámetros del comando
     * @param sistema Sistema principal que ejecuta la lógica de negocio
     * @return Resultado de la ejecución del comando como String
     */
    String ejecutar(String parametros, Sistema sistema);

}