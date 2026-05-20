package es.upm.fis2026.negocio;

import es.upm.fis2026.negocio.model.IUsuario;

public class UserManagerFactory extends UserManager {

    @Override
    public IUsuario creadorUsuario(String tipo){
        IUsuario usuario = null;
        switch (tipo){
            case "Instructor":

                break;
            case "Personal":

                break;
            case "Externo":

                break;
            case "Administrador":

                break;
            case "Estudiante":

                break;
            default:
                throw new RuntimeException("No se encontro el tipo de usuario");
        }
        return usuario;
    }

}
