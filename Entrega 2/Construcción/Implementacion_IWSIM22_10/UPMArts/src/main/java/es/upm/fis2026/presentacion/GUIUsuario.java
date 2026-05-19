package es.upm.fis2026.presentacion;

import java.util.Scanner;

public class GUIUsuario {
    Scanner sc;

    public GUIUsuario(Scanner sc)
    {
        if (sc == null)
            throw new IllegalArgumentException("El scanner no puede ser null");

        this.sc = sc;
    }

    public String pedirNick()
    {
        System.out.print("Introduce el nick: ");
        return sc.nextLine();
    }

    public String pedirNombre()
    {
        System.out.print("Introduce el nombre: ");
        return sc.nextLine();
    }

    public String pedirCorreo()
    {
        System.out.print("Introduce el correo: ");
        return sc.nextLine();
    }

    public String pedirContrasenia()
    {
        System.out.print("Introduce la contraseña: ");
        return sc.nextLine();
    }

}
