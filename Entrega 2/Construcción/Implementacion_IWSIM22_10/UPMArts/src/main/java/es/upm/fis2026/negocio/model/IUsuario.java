package es.upm.fis2026.negocio.model;

/**
 * Interfaz base que define el contrato para todos los usuarios del sistema UPM Arts.
 *
 * Esta interfaz establece las operaciones fundamentales que todo usuario debe
 * implementar, independientemente de su rol (administrador, instructor,
 * participante, etc.).
 *
 * Un usuario en el sistema se caracteriza por tener:
 * <ul>
 *   <li>Un nick (nombre de usuario único para identificación)</li>
 *   <li>Un nombre real</li>
 *   <li>Un correo electrónico de contacto</li>
 *   <li>Una contraseña para autenticación</li>
 * </ul>
 */
public interface IUsuario {

    /**
     * Obtiene el nombre de usuario (nick) del usuario.
     * El nick es único en el sistema y se utiliza para identificación.
     *
     * @return Nick del usuario
     */
    String getNick();

    /**
     * Obtiene el nombre real del usuario.
     *
     * @return Nombre real del usuario
     */
    String getNombre();

    /**
     * Obtiene el correo electrónico del usuario.
     *
     * @return Correo electrónico
     */
    String getCorreo();

    /**
     * Obtiene la contraseña del usuario.
     *
     * @return Contraseña (texto plano - considerar mejora de seguridad)
     * @implNote En un sistema real, este método no debería existir o debería
     *           devolver un hash, no la contraseña en texto plano.
     */
    String getContrasenia();

    /**
     * Establece el nombre de usuario (nick).
     *
     * @param nick Nombre de usuario a asignar
     * @throws IllegalArgumentException si el nick es null o está vacío
     */
    void setNick(String nick);

    /**
     * Establece el nombre real del usuario.
     *
     * @param nombre Nombre real a asignar
     * @throws IllegalArgumentException si el nombre es null o está vacío
     */
    void setNombre(String nombre);

    /**
     * Establece el correo electrónico del usuario.
     *
     * @param correo Correo electrónico a asignar
     * @throws IllegalArgumentException si el correo es null, está vacío,
     *                                  o no tiene formato válido
     */
    void setCorreo(String correo);

    /**
     * Establece la contraseña del usuario.
     *
     * @param contrasenia Contraseña a asignar
     * @throws IllegalArgumentException si la contraseña es null o está vacía
     * @implNote Se recomienda almacenar la contraseña como hash, no en texto plano.
     *           Considerar usar BCrypt, PBKDF2 u otro algoritmo seguro.
     */
    void setContrasenia(String contrasenia);

    /**
     * Devuelve una representación en texto del usuario.
     * Este método debe ser sobrescrito por las clases hijas para incluir
     * sus atributos específicos.
     *
     * @return Cadena con los datos del usuario
     * @implNote Por seguridad, se recomienda NO mostrar la contraseña en la salida o mostrarla enmascarada (ej: "********").
     */
    String mostrar();
}