package es.upm.fis2026.presentacion;

import es.upm.fis2026.sistema.Sistema;

public class ComandoAddEstudiante implements ICommand{

    @Override
    public String ejecutar(String parametros, Sistema sistema) {
        if (parametros == null || parametros.isEmpty()) {
            return "Error: Faltan los parámetros. Uso: addEstudiante nick,nombre,correo,contrasenia,dni,tarjeta,matricula";
        }

        boolean exito = sistema.altaEstudiante(parametros);

        if (exito) {
            return "-> Estudiante registrado y guardado con éxito.";
        } else {
            return "-> Error al registrar el estudiante. Revisa los datos introducidos.";
        }
    }
}
