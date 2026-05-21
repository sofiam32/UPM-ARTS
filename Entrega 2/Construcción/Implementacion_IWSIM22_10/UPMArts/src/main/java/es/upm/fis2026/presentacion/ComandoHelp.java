package es.upm.fis2026.presentacion;

import es.upm.fis2026.sistema.Sistema;

public class ComandoHelp implements ICommand {
    @Override
    public String ejecutar(String parametros, Sistema sistema) {
        StringBuilder sb = new StringBuilder("Lista de comandos:\n");
        for (CommandNames cmd : CommandNames.values()) {
            sb.append("  - ").append(cmd.getComando()).append(cmd.getUso()).append("\n");
        }
        return sb.toString();
    }
}
