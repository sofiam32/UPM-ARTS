package es.upm.fis2026.presentacion;

import es.upm.fis2026.sistema.Sistema;

public class ComandoAddAdministrador implements ICommand{
    @Override
    public String ejecutar(String parametros, Sistema sistema) {
        if (parametros == null || parametros.isEmpty()) {
            return "Error: Faltan los parámetros. Uso: addAdministrador nick,nombre,correo,contrasenia,telefono corporativo";
        }

        boolean exito = sistema.altaAdministrador(parametros);

        if (exito) {
            return "-> Administrador registrado y guardado con éxito.";
        } else {
            return "-> Error al registrar el administrador. Revisa los datos introducidos.";
        }
    }


}
