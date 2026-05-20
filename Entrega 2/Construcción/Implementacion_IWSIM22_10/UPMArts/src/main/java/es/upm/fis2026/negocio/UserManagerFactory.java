package es.upm.fis2026.negocio;

import es.upm.fis2026.negocio.model.*;

public class UserManagerFactory extends UserManager {

    @Override
    public IUsuario creadorUsuario(String tipo, String cadena){
        String[] valores = cadena.split(",");
        switch (tipo){
            case "Instructor":
                return new Instructor(valores);
                break;
            case "Personal":
                return new Personal(valores);
                break;
            case "Externo":
                return new Externo(valores);
                break;
            case "Administrador":
                return new Administrador(valores);
                break;
            case "Estudiante":
                return new Estudiante(valores);
                break;
            default:
                throw new RuntimeException("No se encontro el tipo de usuario");
        }
    }

}
