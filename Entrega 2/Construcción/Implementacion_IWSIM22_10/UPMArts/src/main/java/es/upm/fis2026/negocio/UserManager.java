package es.upm.fis2026.negocio;

import es.upm.fis2026.negocio.model.IUsuario;

/**
 * Clase abstracta que define el contrato para la gestión de creación de usuarios.
 */
public abstract class UserManager {

    /**
     * Crea un usuario del tipo especificado a partir de una cadena de datos.
     *
     * @param tipo Tipo de usuario a crear (ej: "administrador", "estudiante", "externo", "instructor", "personal")
     * @param cadena Cadena con los datos del usuario en formato específico (ej: CSV)
     * @return Usuario creado implementando la interfaz IUsuario
     */
    public abstract IUsuario creadorUsuario(String tipo, String cadena);
}