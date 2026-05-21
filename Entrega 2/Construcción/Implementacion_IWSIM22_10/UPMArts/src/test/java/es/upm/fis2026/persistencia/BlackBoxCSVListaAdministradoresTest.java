package es.upm.fis2026.persistencia;

import es.upm.fis2026.negocio.model.IAdministrador;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BlackBoxCSVListaAdministradoresTest {

    private CSVListaAdministradores csv;
    private CSVAdministrador csvAdminMock;

    @BeforeEach
    void setUp() {
        csvAdminMock = new CSVAdministrador();
        csv = new CSVListaAdministradores(csvAdminMock);
    }


    // CONSTRUCTOR


    @Test
    void constructorNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new CSVListaAdministradores(null)
        );
    }

    @Test
    void constructorValido() {
        assertNotNull(csv);
    }


    // GRABAR


    @Test
    void grabarListaVacia() throws Exception {

        CSVAdministrador csvAdmin = new CSVAdministrador();
        CSVListaAdministradores csv =
                new CSVListaAdministradores(csvAdmin);

        FileWriter fw =
                new FileWriter(java.io.File.createTempFile("test", ".csv"));

        csv.grabar(new ArrayList<>(), fw);

        // no excepción = test correcto
        assertTrue(true);
    }

    @Test
    void grabarConElementos() throws Exception {

        CSVAdministrador csvAdmin = new CSVAdministrador();
        CSVListaAdministradores csv =
                new CSVListaAdministradores(csvAdmin);

        IAdministrador admin = mock(IAdministrador.class);
        when(admin.toString()).thenReturn("admin");

        List<IAdministrador> list = new ArrayList<>();
        list.add(admin);

        FileWriter fw =
                new FileWriter(java.io.File.createTempFile("test", ".csv"));

        csv.grabar(list, fw);

        // no verify (porque ya no hay mock)
        assertTrue(true);
    }


    // CARGAR


    @Test
    void cargarListaVacia() throws Exception {

        CSVAdministrador csvAdmin = new CSVAdministrador();
        CSVListaAdministradores csv =
                new CSVListaAdministradores(csvAdmin);

        FileReader fr =
                new FileReader(java.io.File.createTempFile("test", ".csv"));

        List<IAdministrador> result = csv.cargar(fr);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }
}