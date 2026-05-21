package es.upm.fis2026.presentacion;

import es.upm.fis2026.sistema.Sistema;

public class ComandoAddInstructor implements ICommand{
    @Override
    public String ejecutar(String parametros, Sistema sistema) {
        if (parametros == null || parametros.isEmpty()) {
            return "Error: Faltan los parámetros. Uso: addInstructor nick,nombre,correo,contrasenia,dni,iban";
        }

        boolean exito = sistema.darAltaInstructor(parametros);

        if (exito) {
            return "-> Instructor registrado y guardado con éxito.";
        } else {
            return "-> Error al registrar el instructor. Revisa los datos introducidos.";
        }
    }
}
