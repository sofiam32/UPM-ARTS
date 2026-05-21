package es.upm.fis2026.presentacion.comandos;

import es.upm.fis2026.presentacion.ICommand;
import es.upm.fis2026.sistema.Sistema;

/**
 * Comando para añadir un nuevo usuario externo al sistema.
 */
public class ComandoAddExterno implements ICommand {

    /**
     * Ejecuta el comando para registrar un nuevo usuario externo.
     *
     * @param parametros Cadena con los parámetros del comando en formato CSV:
     *                   nick,nombre,correo,contrasenia,dni,tarjeta
     * @param sistema Sistema principal que ejecuta la lógica de negocio
     * @return Mensaje indicando el resultado del registro
     */
    @Override
    public String ejecutar(String parametros, Sistema sistema) {
        // Validación: los parámetros no pueden estar vacíos
        if (parametros == null || parametros.isEmpty()) {
            return "Error: Faltan los parámetros. Uso: addExterno nick,nombre,correo,contrasenia,dni,tarjeta";
        }

        // Intenta registrar el usuario externo con los parámetros proporcionados
        boolean exito = sistema.altaExterno(parametros);

        // Devuelve el resultado del registro
        if (exito) {
            return "-> Externo registrado y guardado con éxito.";
        } else {
            return "-> Error al registrar el externo. Revisa los datos introducidos.";
        }
    }
}