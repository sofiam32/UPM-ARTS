package es.upm.fis2026.presentacion;

import es.upm.fis2026.sistema.Sistema;

import java.util.Scanner;

/**
 * Clase principal de la interfaz de usuario del sistema UPM Arts.
 * Gestiona el bucle de comandos por consola y la interacción con el usuario.
 */
public class GUISistema {

    /** Fábrica que crea los comandos según el tipo solicitado */
    private FabricanteComandos factoria;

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
    public void runCommands(){
        // Scanner para leer la entrada del usuario por consola
        Scanner sc = new Scanner(System.in);
        boolean exit = false;  // Bandera para controlar la salida del bucle

        // Mensajes de bienvenida
        System.out.println("=== Bienvenido a UPM Arts ===");
        System.out.println("Escribe 'help' para ver los comandos disponibles.");

        // Bucle principal: se ejecuta hasta que el usuario escriba "exit"
        while(!exit){
            System.out.print("\nUPM-Arts> ");  // Prompt indicando que espera un comando
            exit = runCommand(sc);             // Ejecuta el comando y actualiza la bandera
        }

        sc.close();  // Cierra el scanner al salir
    }

    /**
     * Ejecuta un comando individual leído del scanner.
     *
     * @param scanner Scanner para leer la entrada del usuario
     * @return true si el comando es de salida (exit), false en caso contrario
     */
    private boolean runCommand(Scanner scanner) {
        boolean exit = false;

        // Lee la línea completa y elimina espacios al inicio y final
        String comandoLinea = scanner.nextLine().trim();

        // Si la línea está vacía, no hace nada y continúa
        if (comandoLinea.isEmpty()) return false;

        // Divide el comando en nombre y parámetros
        // Ejemplo: "addEstudiante juan,Juan,..." -> ["addEstudiante", "juan,Juan,..."]
        String[] partes = comandoLinea.split(" ", 2);
        String cmdName = partes[0];                    // Nombre del comando
        String parametros = (partes.length > 1) ? partes[1] : "";  // Parámetros (si existen)

        try {
            // Convierte el nombre del comando a su enum correspondiente
            CommandNames command = CommandNames.fromValue(cmdName);

            // Si es comando de salida, guarda los datos y termina el bucle
            if (command == CommandNames.EXIT) {
                sistema.guardarTodosLosDatos();  // Guarda todos los datos en CSV antes de salir
                System.out.println("Saliendo del sistema.");
                exit = true;
            } else {
                // Obtiene el comando de la fábrica y lo ejecuta
                ICommand comandoleido = factoria.getComando(command);
                if (comandoleido != null) {
                    String resultado = comandoleido.ejecutar(parametros, sistema);
                    System.out.println(resultado);  // Muestra el resultado de la ejecución
                }
            }
        } catch (UnsupportedOperationException e) {
            // Captura comandos no soportados (comando no existe)
            System.out.println(e.getMessage() + " Escribe 'help' para ver la lista de comandos.");
        }

        return exit;
    }
}