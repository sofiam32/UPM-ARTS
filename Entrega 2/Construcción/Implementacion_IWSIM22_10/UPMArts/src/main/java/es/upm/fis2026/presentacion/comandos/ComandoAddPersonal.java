package es.upm.fis2026.presentacion.comandos;

import es.upm.fis2026.presentacion.ICommand;
import es.upm.fis2026.sistema.Sistema;

/**
 * Comando para añadir un nuevo miembro de personal al sistema.
 */
public class ComandoAddPersonal implements ICommand {

    /**
     * Ejecuta el comando para registrar un nuevo miembro de personal.
     *
     * @param parametros Cadena con los parámetros del comando en formato CSV:
     *                   nick,nombre,correo,contrasenia,dni,tarjeta,antiguedad
     * @param sistema Sistema principal que ejecuta la lógica de negocio
     * @return Mensaje indicando el resultado del registro
     */
    @Override
    public String ejecutar(String parametros, Sistema sistema) {
        // Validación: los parámetros no pueden estar vacíos
        if (parametros == null || parametros.isEmpty()) {
            return "Error: Faltan los parámetros. Uso: addPersonal nick,nombre,correo,contrasenia,dni,tarjeta,antiguedad";
        }

        // Intenta registrar el personal con los parámetros proporcionados
        boolean exito = sistema.altaPersonal(parametros);

        // Devuelve el resultado del registro
        if (exito) {
            return "-> Personal registrado y guardado con éxito.";
        } else {
            return "-> Error al registrar el personal. Revisa los datos introducidos.";
        }
    }
}