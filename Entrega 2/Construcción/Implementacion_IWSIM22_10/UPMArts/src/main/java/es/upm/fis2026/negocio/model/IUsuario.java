package es.upm.fis2026.negocio.model;

public interface IUsuario {

    public String getNick();

    public String getNombre();

    public String getCorreo();

    public String getContrasenia();

    public void setNick(String nick);

    public void setNombre(String nombre);

    public void setCorreo(String correo);

    public void setContrasenia(String contrasenia);

    public String mostrar();

}
