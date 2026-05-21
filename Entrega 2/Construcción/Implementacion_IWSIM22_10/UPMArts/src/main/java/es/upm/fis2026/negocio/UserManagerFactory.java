package es.upm.fis2026.negocio;

import es.upm.fis2026.negocio.model.*;

/**
 * Fábrica concreta para la creación de usuarios.
 * Extiende UserManager e implementa el método de creación según el tipo de usuario.
 */
public class UserManagerFactory extends UserManager {

    /**
     * Crea un usuario del tipo especificado a partir de una cadena CSV.
     *
     * @param tipo Tipo de usuario a crear ("Instructor", "Personal", "Externo", "Administrador", "Estudiante")
     * @param cadena Cadena con los datos del usuario separados por comas (formato CSV)
     * @return Usuario creado implementando IUsuario
     * @throws RuntimeException si el tipo de usuario no es reconocido
     */
    @Override
    public IUsuario creadorUsuario(String tipo, String cadena) {
        // Divide la cadena en valores individuales usando la coma como separador
        String[] valores = cadena.split(",");

        // Selecciona el tipo de usuario a crear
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