package es.upm.fis2026.persistencia;

import es.upm.fis2026.negocio.model.IPersonal;
import es.upm.fis2026.negocio.model.Personal;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Field;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BlackBoxCSVListaPersonalTest {

    @TempDir
    Path tempDir;

    private IPersonal crearPersonal(String nick, String nombre, String correo,
                                    String contrasenia, String dni, String tarjeta,
                                    String antiguedad) {
        return new Personal(nick, nombre, correo, contrasenia, dni, tarjeta, antiguedad);
    }

    private void setCampo(Object objeto, String nombreCampo, Object valor) throws Exception {
        Field campo = objeto.getClass().getDeclaredField(nombreCampo);
        campo.setAccessible(true);
        campo.set(objeto, valor);
    }

    // CP1: v1 v3 v4
    @Test
    void grabarListaVacia() throws Exception {
        CSVListaPersonal csvListaPersonal = new CSVListaPersonal();

        List<IPersonal> lista = new ArrayList<>();

        File fichero = tempDir.resolve("personal_vacio.csv").toFile();
        FileWriter fw = new FileWriter(fichero);

        assertDoesNotThrow(() -> csvListaPersonal.grabar(lista, fw));

        fw.close();

        assertTrue(fichero.exists());
        assertEquals(0, fichero.length());
    }

    // CP2: v2 v3 v4
    @Test
    void grabarListaConElementos() throws Exception {
        CSVListaPersonal csvListaPersonal = new CSVListaPersonal();

        List<IPersonal> lista = new ArrayList<>();

        IPersonal personal1 = crearPersonal(
                "ana92",
                "Ana García",
                "ana.garcia@upm.es",
                "Pass1234",
                "12345678Z",
                "4111111111111111",
                "5"
        );

        lista.add(personal1);

        File fichero = tempDir.resolve("personal.csv").toFile();
        FileWriter fw = new FileWriter(fichero);

        assertDoesNotThrow(() -> csvListaPersonal.grabar(lista, fw));

        fw.close();

        assertTrue(fichero.exists());
        assertTrue(fichero.length() > 0);
    }

    // CP3: n1 v3 v4
    @Test
    void grabarListaNull() throws Exception {
        CSVListaPersonal csvListaPersonal = new CSVListaPersonal();

        File fichero = tempDir.resolve("personal_lista_null.csv").toFile();
        FileWriter fw = new FileWriter(fichero);

        assertThrows(Exception.class, () -> csvListaPersonal.grabar(null, fw));

        fw.close();
    }

    // CP4: v1 n2 v4
    @Test
    void grabarFileWriterNull() {
        CSVListaPersonal csvListaPersonal = new CSVListaPersonal();

        List<IPersonal> lista = new ArrayList<>();

        assertThrows(Exception.class, () -> csvListaPersonal.grabar(lista, null));
    }

    // CP5: v1 v3 n3
    @Test
    void grabarCSVPersonalNull() throws Exception {
        CSVListaPersonal csvListaPersonal = new CSVListaPersonal();

        List<IPersonal> lista = new ArrayList<>();

        IPersonal personal1 = crearPersonal(
                "ana92",
                "Ana García",
                "ana.garcia@upm.es",
                "Pass1234",
                "12345678Z",
                "4111111111111111",
                "5"
        );

        lista.add(personal1);

        setCampo(csvListaPersonal, "csvPersonal", null);

        File fichero = tempDir.resolve("personal_csv_null.csv").toFile();
        FileWriter fw = new FileWriter(fichero);

        assertThrows(Exception.class, () -> csvListaPersonal.grabar(lista, fw));

        fw.close();
    }

    // CP1: v1 v3 v4
    @Test
    void cargarListaVacia() throws Exception {
        CSVListaPersonal csvListaPersonal = new CSVListaPersonal();

        File fichero = tempDir.resolve("personal_vacio.csv").toFile();
        FileWriter fw = new FileWriter(fichero);
        fw.close();

        FileReader fr = new FileReader(fichero);

        List<IPersonal> listaCargada = csvListaPersonal.cargar(fr);

        fr.close();

        assertNotNull(listaCargada);
        assertTrue(listaCargada.isEmpty());
    }

    // CP2: v2 v3 v4
    @Test
    void cargarListaConElementos() throws Exception {
        CSVListaPersonal csvListaPersonal = new CSVListaPersonal();

        File fichero = tempDir.resolve("personal.csv").toFile();
        FileWriter fw = new FileWriter(fichero);

        fw.write("ana92;Ana García;ana.garcia@upm.es;Pass1234;4111111111111111;12345678Z;5\n");

        fw.close();

        FileReader fr = new FileReader(fichero);

        List<IPersonal> listaCargada = csvListaPersonal.cargar(fr);

        fr.close();

        assertNotNull(listaCargada);
        assertEquals(1, listaCargada.size());
        assertEquals("ana.garcia@upm.es", listaCargada.get(0).getCorreo());
    }

    // CP3: n1 v3 v4
    @Test
    void cargarFicheroMalFormado() throws Exception {
        CSVListaPersonal csvListaPersonal = new CSVListaPersonal();

        File fichero = tempDir.resolve("personal_mal_formado.csv").toFile();

        FileWriter fw = new FileWriter(fichero);
        fw.write("ana92;Ana García;ana.garcia@upm.es\n");
        fw.close();

        FileReader fr = new FileReader(fichero);

        assertThrows(Exception.class, () -> csvListaPersonal.cargar(fr));

        fr.close();
    }

    // CP4: v1 n2 v4
    @Test
    void cargarFileReaderNull() {
        CSVListaPersonal csvListaPersonal = new CSVListaPersonal();

        assertThrows(Exception.class, () -> csvListaPersonal.cargar(null));
    }

    // CP5: v1 v3 n3
    @Test
    void cargarCSVPersonalNull() throws Exception {
        CSVListaPersonal csvListaPersonal = new CSVListaPersonal();

        setCampo(csvListaPersonal, "csvPersonal", null);

        File fichero = tempDir.resolve("personal.csv").toFile();
        FileWriter fw = new FileWriter(fichero);
        fw.close();

        FileReader fr = new FileReader(fichero);

        assertThrows(Exception.class, () -> csvListaPersonal.cargar(fr));

        fr.close();
    }
}