package es.upm.fis2026.presentacion;

import es.upm.fis2026.sistema.Sistema;

public class ComandoAddPersonal implements ICommand {
    @Override
    public String ejecutar(String parametros, Sistema sistema) {
        if (parametros == null || parametros.isEmpty()) {
            return "Error: Faltan los parámetros. Uso: addPersonal nick,nombre,correo,contrasenia,dni,tarjeta,antiguedad";
        }

        boolean exito = sistema.altaPersonal(parametros);

        if (exito) {
            return "-> Personal registrado y guardado con éxito.";
        } else {
            return "-> Error al registrar el personal. Revisa los datos introducidos.";
        }
    }
}
