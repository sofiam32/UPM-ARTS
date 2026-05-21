package es.upm.fis2026.negocio.model;

public interface IUsuario {

     String getNick();

     String getNombre();

     String getCorreo();

     String getContrasenia();

     void setNick(String nick);

     void setNombre(String nombre);

     void setCorreo(String correo);

     void setContrasenia(String contrasenia);

     String mostrar();

}
