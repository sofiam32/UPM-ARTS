package es.upm.fis2026.presentacion.comandos;

import es.upm.fis2026.presentacion.ICommand;
import es.upm.fis2026.sistema.Sistema;

/**
 * Comando para añadir un nuevo estudiante al sistema.
 */
public class ComandoAddEstudiante implements ICommand {

    /**
     * Ejecuta el comando para registrar un nuevo estudiante.
     *
     * @param parametros Cadena con los parámetros del comando en formato CSV:
     *                   nick,nombre,correo,contrasenia,dni,tarjeta,matricula
     * @param sistema Sistema principal que ejecuta la lógica de negocio
     * @return Mensaje indicando el resultado del registro
     */
    @Override
    public String ejecutar(String parametros, Sistema sistema) {
        // Validación: los parámetros no pueden estar vacíos
        if (parametros == null || parametros.isEmpty()) {
            return "Error: Faltan los parámetros. Uso: addEstudiante nick,nombre,correo,contrasenia,dni,tarjeta,matricula";
        }

        // Intenta registrar el estudiante con los parámetros proporcionados
        boolean exito = sistema.altaEstudiante(parametros);

        // Devuelve el resultado del registro
        if (exito) {
            return "-> Estudiante registrado y guardado con éxito.";
        } else {
            return "-> Error al registrar el estudiante. Revisa los datos introducidos.";
        }
    }
}