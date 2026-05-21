package es.upm.fis2026.presentacion;

import es.upm.fis2026.sistema.Sistema;

import java.util.Scanner;

public class GUISistema {

    private FabricanteComandos factoria;
    private Sistema sistema;

    public GUISistema(Sistema sistema) {
        this.sistema = sistema;
        this.factoria = new FabricanteComandos();
    }

    public void runCommands(){
        Scanner sc = new Scanner(System.in);
        boolean exit = false;

        System.out.println("=== Bienvenido a UPM Arts ===");
        System.out.println("Escribe 'help' para ver los comandos disponibles.");

        while(!exit){
            System.out.print("\nUPM-Arts> ");
            exit = runCommand(sc);
        }
        sc.close();
    }

    private boolean runCommand(Scanner scanner) {
        boolean exit = false;
        String comandoLinea = scanner.nextLine().trim();

        if (comandoLinea.isEmpty()) return false;

        String[] partes = comandoLinea.split(" ", 2);
        String cmdName = partes[0];
        String parametros = (partes.length > 1) ? partes[1] : "";

        try {
            CommandNames command = CommandNames.fromValue(cmdName);

            if (command == CommandNames.EXIT) {
                System.out.println("Saliendo del sistema.");
                exit = true;
            } else {
                ICommand comandoleido = factoria.getComando(command);
                if (comandoleido != null) {
                    System.out.println(comandoleido.ejecutar(parametros, sistema));
                }
            }
        } catch (UnsupportedOperationException e) {
            System.out.println(e.getMessage() + " Escribe 'help' para ver la lista de comandos.");
        }

        return exit;
    }
}
