package es.upm.fis2026.presentacion;

import es.upm.fis2026.sistema.Sistema;

import java.util.Scanner;

/**
 * Clase principal de la interfaz de usuario del sistema UPM Arts.
 * Gestiona el bucle de comandos por consola y la interacción con el usuario.
 */
public class GUISistema {

    /** Fábrica para crear comandos según el tipo solicitado */
    private FabricanteComandosParametrizada factoria;

    /** Referencia al sistema principal que ejecuta la lógica de negocio */
    private Sistema sistema;

    /**
     * Constructor que recibe el sistema principal.
     *
     * @param sistema Sistema principal de la aplicación
     */
    public GUISistema(Sistema sistema) {
        this.sistema = sistema;
        this.factoria = new FabricanteComandos();
    }

    /**
     * Inicia el bucle principal de comandos.
     * Lee comandos del usuario y los ejecuta hasta que se ingrese el comando de salida.
     */
    public void runCommands() {
        Scanner sc = new Scanner(System.in);
        boolean exit = false;

        // Muestra mensaje de bienvenida
        System.out.println("=== Bienvenido a UPM Arts ===");
        System.out.println("Escribe 'help' para ver los comandos disponibles.");

        // Bucle principal de comandos
        while(!exit){
            System.out.print("\nUPM-Arts> ");
            exit = runCommand(sc);
        }
        sc.close();
    }

    /**
     * Ejecuta un comando individual leído del scanner.
     *
     * @param scanner Scanner para leer la entrada del usuario
     * @return true si el comando es de salida, false en caso contrario
     */
    private boolean runCommand(Scanner scanner) {
        boolean exit = false;
        String comandoLinea = scanner.nextLine().trim();

        // Si la línea está vacía, no hace nada
        if (comandoLinea.isEmpty()) return false;

        // Divide el comando en nombre y parámetros
        String[] partes = comandoLinea.split(" ", 2);
        String cmdName = partes[0];
        String parametros = (partes.length > 1) ? partes[1] : "";

        try {
            // Convierte el nombre del comando a su enum correspondiente
            CommandNames command = CommandNames.fromValue(cmdName);

            // Si es comando de salida, termina el bucle
            if (command == CommandNames.EXIT) {
                System.out.println("Saliendo del sistema.");
                exit = true;
            } else {
                // Obtiene el comando de la fábrica y lo ejecuta
                ICommand comandoleido = factoria.getComando(command);
                if (comandoleido != null) {
                    System.out.println(comandoleido.ejecutar(parametros, sistema));
                }
            }
        } catch (UnsupportedOperationException e) {
            // Captura comandos no soportados y muestra ayuda
            System.out.println(e.getMessage() + " Escribe 'help' para ver la lista de comandos.");
        }

        return exit;
    }
}