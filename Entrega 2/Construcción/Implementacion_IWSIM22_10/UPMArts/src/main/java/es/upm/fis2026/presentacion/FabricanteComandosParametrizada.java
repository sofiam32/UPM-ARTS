package es.upm.fis2026.presentacion;

public interface FabricanteComandosParametrizada {

    ICommand getComando (CommandNames tipo);

}
