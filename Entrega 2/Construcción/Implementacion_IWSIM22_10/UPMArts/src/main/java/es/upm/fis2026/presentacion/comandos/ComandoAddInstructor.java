package es.upm.fis2026.presentacion.comandos;

import es.upm.fis2026.presentacion.ICommand;
import es.upm.fis2026.sistema.Sistema;

/**
 * Comando para añadir un nuevo instructor al sistema.
 */
public class ComandoAddInstructor implements ICommand {

    /**
     * Ejecuta el comando para registrar un nuevo instructor.
     *
     * @param parametros Cadena con los parámetros del comando en formato CSV:
     *                   nick,nombre,correo,contrasenia,dni,iban
     * @param sistema Sistema principal que ejecuta la lógica de negocio
     * @return Mensaje indicando el resultado del registro
     */
    @Override
    public String ejecutar(String parametros, Sistema sistema) {
        // Validación: los parámetros no pueden estar vacíos
        if (parametros == null || parametros.isEmpty()) {
            return "Error: Faltan los parámetros. Uso: addInstructor nick,nombre,correo,contrasenia,dni,iban";
        }

        // Intenta registrar el instructor con los parámetros proporcionados
        boolean exito = sistema.darAltaInstructor(parametros);

        // Devuelve el resultado del registro
        if (exito) {
            return "-> Instructor registrado y guardado con éxito.";
        } else {
            return "-> Error al registrar el instructor. Revisa los datos introducidos.";
        }
    }
}