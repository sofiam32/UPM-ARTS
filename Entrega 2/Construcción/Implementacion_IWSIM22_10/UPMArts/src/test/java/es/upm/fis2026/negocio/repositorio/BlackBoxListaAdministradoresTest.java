package es.upm.fis2026.negocio.repositorio;

import es.upm.fis2026.negocio.model.IAdministrador;
import es.upm.fis2026.persistencia.ICSVListaAdministradores;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class BlackBoxListaAdministradoresTest {

    private ListaAdministradores lista;
    private ICSVListaAdministradores csvMock;
    private IAdministrador adminMock;

    @BeforeEach
    void setUp() {
        csvMock = mock(ICSVListaAdministradores.class);
        adminMock = mock(IAdministrador.class);

        lista = new ListaAdministradores(csvMock);
    }

    //CONSTRUCTOR
    @Test
    void constructorValido() {
        assertNotNull(lista);
        assertTrue(lista.getAdministradores().isEmpty());
    }

    @Test
    void constructorCsvNull() {
        assertThrows(
                NullPointerException.class,
                () -> new ListaAdministradores(null)
        );
    }

    //setAdministradores
    @Test
    void setAdministradoresCorrecto() {
        ArrayList<IAdministrador> admins = new ArrayList<>();

        lista.setAdministradores(admins);

        assertEquals(admins, lista.getAdministradores());
    }

    @Test
    void setAdministradoresNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> lista.setAdministradores(null)
        );
    }

    //getAdministrador

    @Test
    void getAdministradorCorrecto() {

        when(adminMock.getCorreo()).thenReturn("admin@test.com");

        lista.aniadirAdministrador(adminMock);

        IAdministrador resultado =
                lista.getAdministrador("admin@test.com");

        assertEquals(adminMock, resultado);
    }

    @Test
    void getAdministradorCorreoNull() {

        assertThrows(
                IllegalArgumentException.class,
                () -> lista.getAdministrador(null)
        );
    }

    @Test
    void getAdministradorNoExiste() {

        when(adminMock.getCorreo()).thenReturn("otro@test.com");

        lista.aniadirAdministrador(adminMock);

        assertThrows(
                IllegalArgumentException.class,
                () -> lista.getAdministrador("admin@test.com")
        );
    }

    //aniadirAdministrador

    @Test
    void aniadirAdministradorCorrecto() {
        lista.aniadirAdministrador(adminMock);

        assertEquals(1, lista.getAdministradores().size());
    }

    @Test
    void aniadirAdministradorNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> lista.aniadirAdministrador(null)
        );
    }

    //listaAdministradores

    @Test
    void listaAdministradoresVacia() {

        String resultado = lista.listaAdministradores();

        assertEquals("", resultado);
    }

    @Test
    void listaAdministradoresConDatos() {

        when(adminMock.mostrar()).thenReturn("Administrador 1");

        lista.aniadirAdministrador(adminMock);

        String resultado = lista.listaAdministradores();

        assertTrue(resultado.contains("Administrador 1"));
    }
}