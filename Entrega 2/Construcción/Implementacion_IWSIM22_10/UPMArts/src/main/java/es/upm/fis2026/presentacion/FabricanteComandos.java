package es.upm.fis2026.presentacion;

public class FabricanteComandos implements FabricanteComandosParametrizada{
    public ICommand getComando (CommandNames tipo) {
        ICommand comando;
        switch (tipo) {
            case LOGIN:
                comando = new ComandoLogin();
                break;
            case LOGOUT:
                comando = new ComandoLogout();
                break;
            case CREATE_USER:
                comando = new ComandoCreateUser();
                break;
            case CREATE_PLAN:
                comando = new ComandoCreatePlan();
                break;
            case EXIT:
                comando = new ComandoExit();
                break;
            default:
                comando = null;
        }
        return comando;
    }
}
