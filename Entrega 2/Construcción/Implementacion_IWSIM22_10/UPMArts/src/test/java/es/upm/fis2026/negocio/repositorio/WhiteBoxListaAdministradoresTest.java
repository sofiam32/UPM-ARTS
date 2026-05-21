package es.upm.fis2026.negocio.repositorio;

import es.upm.fis2026.negocio.model.IAdministrador;
import es.upm.fis2026.persistencia.ICSVListaAdministradores;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

class WhiteBoxListaAdministradoresTest {

    private ListaAdministradores lista;
    private ICSVListaAdministradores csvMock;
    private IAdministrador adminMock;

    @BeforeEach
    void setUp() {

        csvMock = mock(ICSVListaAdministradores.class);

        adminMock = mock(IAdministrador.class);

        lista = new ListaAdministradores(csvMock);
    }


    // CONSTRUCTOR ListaAdministradores(List, CSV)


    @Test
    void constructorListaNull() {

        assertThrows(
                NullPointerException.class,
                () -> new ListaAdministradores(null, csvMock)
        );
    }

    @Test
    void constructorCsvNull() {

        List<IAdministrador> admins = new ArrayList<>();

        assertThrows(
                NullPointerException.class,
                () -> new ListaAdministradores(admins, null)
        );
    }

    @Test
    void constructorCorrecto() {

        List<IAdministrador> admins = new ArrayList<>();

        ListaAdministradores l =
                new ListaAdministradores(admins, csvMock);

        assertNotNull(l);
    }


    // CONSTRUCTOR ListaAdministradores(CSV)


    @Test
    void constructorSoloCsvNull() {

        assertThrows(
                NullPointerException.class,
                () -> new ListaAdministradores((ICSVListaAdministradores) null)
        );
    }

    @Test
    void constructorSoloCsvCorrecto() {

        ListaAdministradores l =
                new ListaAdministradores(csvMock);

        assertNotNull(l);

        assertTrue(l.getAdministradores().isEmpty());
    }


    // getAdministradores


    @Test
    void getAdministradoresCobertura() {

        List<IAdministrador> admins =
                lista.getAdministradores();

        assertNotNull(admins);
    }


    // setAdministradores


    @Test
    void setAdministradoresNull() {

        assertThrows(
                IllegalArgumentException.class,
                () -> lista.setAdministradores(null)
        );
    }

    @Test
    void setAdministradoresCorrecto() {

        List<IAdministrador> admins =
                new ArrayList<>();

        lista.setAdministradores(admins);

        assertEquals(admins,
                lista.getAdministradores());
    }


    // getCsvAdministradores


    @Test
    void getCsvAdministradoresCobertura() {

        assertEquals(csvMock,
                lista.getCsvAdministradores());
    }


    // setCsvAdministradores


    @Test
    void setCsvAdministradoresNull() {

        assertThrows(
                IllegalArgumentException.class,
                () -> lista.setCsvAdministradores(null)
        );
    }

    @Test
    void setCsvAdministradoresCorrecto() {

        ICSVListaAdministradores nuevoCsv =
                mock(ICSVListaAdministradores.class);

        lista.setCsvAdministradores(nuevoCsv);

        assertEquals(nuevoCsv,
                lista.getCsvAdministradores());
    }


    // aniadirAdministrador


    @Test
    void aniadirAdministradorNull() {

        assertThrows(
                IllegalArgumentException.class,
                () -> lista.aniadirAdministrador(null)
        );
    }

    @Test
    void aniadirAdministradorCorrecto() {

        lista.aniadirAdministrador(adminMock);

        assertEquals(1,
                lista.getAdministradores().size());
    }


    // grabar


    @Test
    void grabarCobertura() {

        FileWriter fw;

        try {
            java.io.File file = java.io.File.createTempFile("test", ".csv");
            fw = new FileWriter(file);

            lista.grabar(fw);

            verify(csvMock).grabar(anyList(), eq(fw));

        } catch (Exception e) {
            fail(e);
        }
    }


    // cargar


    @Test
    void cargarCobertura() {

        FileReader fr;

        try {
            java.io.File file = java.io.File.createTempFile("test", ".csv");
            fr = new java.io.FileReader(file);

            List<IAdministrador> admins = new ArrayList<>();
            admins.add(adminMock);

            when(csvMock.cargar(fr)).thenReturn(admins);

            lista.cargar(fr);

            assertEquals(1, lista.getAdministradores().size());

            verify(csvMock, times(1)).cargar(fr);

        } catch (Exception e) {
            fail(e);
        }
    }


    // listaAdministradores

    @Test
    void listaAdministradoresListaVacia() {

        String resultado =
                lista.listaAdministradores();

        assertEquals("", resultado);
    }

    @Test
    void listaAdministradoresUnElemento() {

        when(adminMock.mostrar())
                .thenReturn("Admin1");

        lista.aniadirAdministrador(adminMock);

        String resultado =
                lista.listaAdministradores();

        assertTrue(resultado.contains("Admin1"));
    }

    @Test
    void listaAdministradoresVariosElementos() {

        IAdministrador admin2 =
                mock(IAdministrador.class);

        when(adminMock.mostrar())
                .thenReturn("Admin1");

        when(admin2.mostrar())
                .thenReturn("Admin2");

        lista.aniadirAdministrador(adminMock);

        lista.aniadirAdministrador(admin2);

        String resultado =
                lista.listaAdministradores();

        assertTrue(resultado.contains("Admin1"));

        assertTrue(resultado.contains("Admin2"));
    }


    // getAdministrador


    @Test
    void getAdministradorCorreoNull() {

        assertThrows(
                IllegalArgumentException.class,
                () -> lista.getAdministrador(null)
        );
    }

    @Test
    void getAdministradorListaNull() throws Exception {

        Field field =
                ListaAdministradores.class
                        .getDeclaredField("administradores");

        field.setAccessible(true);

        field.set(lista, null);

        assertThrows(
                IllegalStateException.class,
                () -> lista.getAdministrador("admin@upm.es")
        );
    }

    @Test
    void getAdministradorListaVacia() {

        assertThrows(
                IllegalArgumentException.class,
                () -> lista.getAdministrador("admin@upm.es")
        );
    }

    @Test
    void getAdministradorPrimero() {

        IAdministrador admin2 =
                mock(IAdministrador.class);

        when(adminMock.getCorreo())
                .thenReturn("primero@upm.es");

        when(admin2.getCorreo())
                .thenReturn("segundo@upm.es");

        lista.aniadirAdministrador(adminMock);

        lista.aniadirAdministrador(admin2);

        IAdministrador resultado =
                lista.getAdministrador("primero@upm.es");

        assertEquals(adminMock, resultado);
    }

    @Test
    void getAdministradorUltimo() {

        IAdministrador admin2 =
                mock(IAdministrador.class);

        when(adminMock.getCorreo())
                .thenReturn("uno@upm.es");

        when(admin2.getCorreo())
                .thenReturn("ultimo@upm.es");

        lista.aniadirAdministrador(adminMock);

        lista.aniadirAdministrador(admin2);

        IAdministrador resultado =
                lista.getAdministrador("ultimo@upm.es");

        assertEquals(admin2, resultado);
    }

    @Test
    void getAdministradorNoExiste() {

        when(adminMock.getCorreo())
                .thenReturn("otro@upm.es");

        lista.aniadirAdministrador(adminMock);

        assertThrows(
                IllegalArgumentException.class,
                () -> lista.getAdministrador("no@upm.es")
        );
    }
}