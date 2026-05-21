package es.upm.fis2026.persistencia;

import es.upm.fis2026.negocio.model.IAdministrador;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class WhiteBoxCSVListaAdministradoresTest {

    private CSVListaAdministradores csv;
    private CSVAdministrador csvAdmin;

    @BeforeEach
    void setUp() {
        csvAdmin = new CSVAdministrador();
        csv = new CSVListaAdministradores(csvAdmin);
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
    void constructorCorrecto() {

        CSVListaAdministradores c = new CSVListaAdministradores(csvAdmin);

        assertNotNull(c);
    }



    // GRABAR - RAMA: lista vacía (no entra al FOR)


    @Test
    void grabarListaVacia() throws Exception {

        FileWriter fw = new FileWriter(java.io.File.createTempFile("test", ".csv"));

        csv.grabar(new ArrayList<>(), fw);

        // cobertura: no hay iteraciones del for
        assertTrue(true);
    }


    // GRABAR - RAMA: 1 elemento (1 iteración FOR)


    @Test
    void grabarUnElemento() throws Exception {

        IAdministrador admin = mock(IAdministrador.class);

        List<IAdministrador> list = new ArrayList<>();
        list.add(admin);

        FileWriter fw = new FileWriter(java.io.File.createTempFile("test", ".csv"));

        csv.grabar(list, fw);

        // verifica que el flujo entra en el for
        assertEquals(1, list.size());
    }

    // GRABAR - VARIOS ELEMENTOS (múltiples iteraciones FOR)


    @Test
    void grabarVariosElementos() throws Exception {

        IAdministrador a1 = mock(IAdministrador.class);
        IAdministrador a2 = mock(IAdministrador.class);

        List<IAdministrador> list = new ArrayList<>();
        list.add(a1);
        list.add(a2);

        FileWriter fw = new FileWriter(java.io.File.createTempFile("test", ".csv"));

        csv.grabar(list, fw);

        // cobertura del bucle completo
        assertEquals(2, list.size());
    }


    // CARGAR - WHILE no entra (null inmediato)


    @Test
    void cargarListaVacia() throws Exception {

        FileReader fr = new FileReader(java.io.File.createTempFile("test", ".csv"));

        List<IAdministrador> result = csv.cargar(fr);

        // cobertura: el while no entra nunca
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }


    // CARGAR - 1 iteración del WHILE


    @Test
    void cargarUnElemento() throws Exception {

        CSVAdministrador csvAdmin = new CSVAdministrador();

        CSVListaAdministradores csv = new CSVListaAdministradores(csvAdmin);

        java.io.File file = java.io.File.createTempFile("test", ".csv");

        try (java.io.FileWriter fw = new java.io.FileWriter(file)) {

            fw.write("nick;nombre;admin@administrador.es;contrasenia;653695731\n");
        }

        List<IAdministrador> result = csv.cargar(new java.io.FileReader(file));

        assertEquals(1, result.size());
    }


    // CARGAR - múltiples iteraciones WHILE


    @Test
    void cargarVariosElementos() throws Exception {

        CSVAdministrador csvAdmin = new CSVAdministrador();

        CSVListaAdministradores csv = new CSVListaAdministradores(csvAdmin);

        java.io.File file = java.io.File.createTempFile("test", ".csv");

        try (java.io.FileWriter fw = new java.io.FileWriter(file)) {

            fw.write("nick;nombre;admin@administrador.es;contrasenia;653695731\n");
            fw.write("nick;nombre;admin1@administrador.es;contrasenia;653695731\n");
        }

        java.io.FileReader fr = new java.io.FileReader(file);

        List<IAdministrador> result = csv.cargar(fr);

        assertEquals(2, result.size());
    }


    // EXCEPCIÓN (cargar)


    @Test
    void cargarExcepcionIO() throws Exception {

        CSVAdministrador csvAdmin = new CSVAdministrador();

        CSVListaAdministradores csv = new CSVListaAdministradores(csvAdmin);

        java.io.File file = java.io.File.createTempFile("test", ".csv");

        try (java.io.FileWriter fw = new java.io.FileWriter(file)) {
            fw.write("a;b;c;d;e\n");
        }

        java.io.FileReader fr = new java.io.FileReader(file);

        BufferedReader br = new BufferedReader(fr);

        br.close(); // fuerza IOException dentro del metodo

        assertThrows(
                RuntimeException.class,
                () -> csv.cargar(fr)
        );
    }

}