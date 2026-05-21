package es.upm.fis2026.presentacion;

import es.upm.fis2026.sistema.Sistema;

public class ComandoLogin implements ICommand{
    @Override
    public String ejecutar(String parametros, Sistema sistema) {
        if (parametros == null || parametros.isEmpty()) {
            return "Error: Faltan los parámetros. Uso: logging correo,contraseña.";
        }

        boolean exito = sistema.logging(parametros);

        if (exito) {
            return "-> Loggin correcto";
        } else {
            return "-> Error al entrar al logging. Revisa los datos introducidos.";
        }
    }


}
