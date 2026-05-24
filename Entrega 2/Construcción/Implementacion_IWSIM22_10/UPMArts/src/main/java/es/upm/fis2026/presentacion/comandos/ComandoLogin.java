package es.upm.fis2026.presentacion.comandos;

import es.upm.fis2026.presentacion.ICommand;
import es.upm.fis2026.sistema.Sistema;

/**
 * Comando para ejecutar el inicio de sesión (login) de un usuario en el sistema.
 */
public class ComandoLogin implements ICommand {

    /**
     * Ejecuta el comando de login con los parámetros proporcionados.
     *
     * @param parametros Cadena con los parámetros del comando (formato: "correo,contrasenia")
     * @param sistema Sistema principal que ejecuta la lógica de negocio
     * @return Mensaje indicando el resultado del intento de login
     */
    @Override
    public String ejecutar(String parametros, Sistema sistema) {
        // Validación: los parámetros no pueden estar vacíos
        if (parametros == null || parametros.isEmpty()) {
            return "Error: Faltan los parámetros. Uso: login correo,contraseña.";
        }

        // Intenta iniciar sesión con los parámetros proporcionados
        boolean exito = sistema.logging(parametros);

        // Devuelve el resultado del intento de login
        if (exito) {
            return "-> Login correcto";
        } else {
            return "-> Error al hacer login. Revisa los datos introducidos (Puede ser que no exista ese usuario)";
        }
    }
}