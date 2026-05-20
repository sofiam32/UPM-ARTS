package es.upm.fis2026.presentacion;

import java.util.Scanner;

public class GUISistema {

    FabricanteComandos factoria;

    public void runCommands(){
        Scanner sc = new Scanner(System.in);
        boolean exit = false;
        while(!exit){
            exit = runCommand(sc);
        }
    }

    private boolean runCommand(Scanner scanner) {
        boolean exit = false;
        String comando = scanner.nextLine();
        String[] partes = comando.split(" ");
        CommandNames command = CommandNames.fromValue(partes[0]);
        if (command != CommandNames.EXIT) {
            ICommand comandoleido = factoria.getComando(command);
            comandoleido.ejecutar();
        } else {
            exit = true;
        }

        return exit;
    }
}
