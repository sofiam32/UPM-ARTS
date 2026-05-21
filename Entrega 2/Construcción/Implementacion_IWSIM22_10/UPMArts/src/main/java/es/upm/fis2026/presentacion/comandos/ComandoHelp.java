package es.upm.fis2026.presentacion.comandos;

import es.upm.fis2026.presentacion.CommandNames;
import es.upm.fis2026.presentacion.ICommand;
import es.upm.fis2026.sistema.Sistema;

/**
 * Comando para mostrar la ayuda del sistema.
 * Lista todos los comandos disponibles con su formato de uso.
 */
public class ComandoHelp implements ICommand {

    /**
     * Ejecuta el comando de ayuda.
     * Muestra una lista con todos los comandos disponibles y su formato de uso.
     *
     * @param parametros Parámetros del comando (no se utilizan en este comando)
     * @param sistema Sistema principal (no se utiliza en este comando)
     * @return Cadena con la lista de comandos disponibles y su uso
     */
    @Override
    public String ejecutar(String parametros, Sistema sistema) {
        // Construye la lista de comandos con su formato de uso
        StringBuilder sb = new StringBuilder("Lista de comandos:\n");
        for (CommandNames cmd : CommandNames.values()) {
            sb.append("  - ").append(cmd.getComando()).append(cmd.getUso()).append("\n");
        }
        return sb.toString();
    }
}