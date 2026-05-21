package es.upm.fis2026.presentacion;

import es.upm.fis2026.sistema.Sistema;

public interface ICommand {

    String ejecutar(String parametros, Sistema sistema);

}
