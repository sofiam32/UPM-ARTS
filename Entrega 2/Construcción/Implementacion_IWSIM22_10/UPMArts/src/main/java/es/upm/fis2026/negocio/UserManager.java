package es.upm.fis2026.negocio;

import es.upm.fis2026.negocio.model.IUsuario;

public abstract class UserManager {

    public abstract IUsuario creadorUsuario(String tipo, String cadena);

}
