package es.upm.fis2026.negocio;

import es.upm.fis2026.negocio.model.*;

public class UserManagerFactory extends UserManager {

    @Override
    public IUsuario creadorUsuario(String tipo, String cadena){
        String[] valores = cadena.split(",");
        switch (tipo){
            case "Instructor":
                return new Instructor(valores);
            case "Personal":
                return new Personal(valores);
            case "Externo":
                return new Externo(valores);
            case "Administrador":
                return new Administrador(valores);
            case "Estudiante":
                return new Estudiante(valores);
            default:
                throw new RuntimeException("No se encontro el tipo de usuario");
        }
    }

}
