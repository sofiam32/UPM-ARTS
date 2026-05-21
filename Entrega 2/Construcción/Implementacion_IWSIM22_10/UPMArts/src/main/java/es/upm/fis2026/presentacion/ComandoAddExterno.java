package es.upm.fis2026.presentacion;

import es.upm.fis2026.sistema.Sistema;

public class ComandoAddExterno implements  ICommand {
    @Override
    public String ejecutar(String parametros, Sistema sistema) {
        if (parametros == null || parametros.isEmpty()) {
            return "Error: Faltan los parámetros. Uso: addExterno nick,nombre,correo,contrasenia,dni,tarjeta";
        }

        boolean exito = sistema.altaExterno(parametros);

        if (exito) {
            return "-> Externo registrado y guardado con éxito.";
        } else {
            return "-> Error al registrar el externo. Revisa los datos introducidos.";
        }
    }
}
