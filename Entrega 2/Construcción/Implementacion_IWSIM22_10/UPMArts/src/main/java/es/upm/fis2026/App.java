package es.upm.fis2026;

import es.upm.fis2026.sistema.Sistema;

/**
 * Clase principal de la aplicación UPM Arts.
 * Punto de entrada del programa.
 */
public class App {

    /**
     * Método principal que inicia la aplicación.
     * Crea una instancia del sistema y la ejecuta.
     *
     * @param args Argumentos de línea de comandos (no se utilizan)
     */
    public static void main(String[] args) {
        // Crea una instancia del sistema
        Sistema sistema = new Sistema();

        // Inicia el sistema y ejecuta la interfaz de usuario
        sistema.start();
    }
}