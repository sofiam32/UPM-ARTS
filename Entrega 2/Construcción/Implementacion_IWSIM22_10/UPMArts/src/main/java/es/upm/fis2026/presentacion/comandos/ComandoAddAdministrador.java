package es.upm.fis2026.presentacion.comandos;

import es.upm.fis2026.presentacion.ICommand;
import es.upm.fis2026.sistema.Sistema;

/**
 * Comando para añadir un nuevo administrador al sistema.
 */
public class ComandoAddAdministrador implements ICommand {

    /**
     * Ejecuta el comando para registrar un nuevo administrador.
     *
     * @param parametros Cadena con los parámetros del comando en formato CSV:
     *                   nick,nombre,correo,contrasenia,telefonoCorporativo
     * @param sistema Sistema principal que ejecuta la lógica de negocio
     * @return Mensaje indicando el resultado del registro
     */
    @Override
    public String ejecutar(String parametros, Sistema sistema) {
        // Validación: los parámetros no pueden estar vacíos
        if (parametros == null || parametros.isEmpty()) {
            return "Error: Faltan los parámetros. Uso: addAdministrador nick,nombre,correo,contrasenia,telefono corporativo";
        }

        // Intenta registrar el administrador con los parámetros proporcionados
        boolean exito = sistema.altaAdministrador(parametros);

        // Devuelve el resultado del registro
        if (exito) {
            return "-> Administrador registrado y guardado con éxito.";
        } else {
            return "-> Error al registrar el administrador. Revisa los datos introducidos.";
        }
    }
}