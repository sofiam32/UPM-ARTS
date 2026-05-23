package es.upm.fis2026.persistencia;
import es.upm.fis2026.negocio.model.IPersonal;
import es.upm.fis2026.negocio.model.Personal;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WhiteBoxCSVListaPersonalTest {

    @TempDir
    Path tempDir;

    private IPersonal crearPersonal(String nick, String nombre, String correo,
                                    String contrasenia, String dni, String tarjeta,
                                    String antiguedad) {
        return new Personal(nick, nombre, correo, contrasenia, dni, tarjeta, antiguedad);
    }

    // CP1: lista vacía
    @Test
    void grabarListaVacia() throws Exception {
        CSVListaPersonal csv = new CSVListaPersonal();

        List<IPersonal> lista = new ArrayList<>();

        File fichero = tempDir.resolve("personal_vacio.csv").toFile();

        FileWriter fw = new FileWriter(fichero);
        csv.grabar(lista, fw);
        fw.close();

        assertTrue(fichero.exists());
        assertEquals(0, fichero.length());
    }

    // CP2: lista con al menos un personal
    @Test
    void grabarListaConPersonal() throws Exception {
        CSVListaPersonal csv = new CSVListaPersonal();

        List<IPersonal> lista = new ArrayList<>();

        IPersonal personal1 = new Personal(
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
        csv.grabar(lista, fw);

        String contenido = Files.readString(fichero.toPath());

        assertTrue(fichero.exists());
        assertFalse(contenido.isBlank());
        assertTrue(contenido.contains("ana92"));
        assertTrue(contenido.contains("ana.garcia@upm.es"));
    }

    // CP3: error en escritura
    @Test
    void grabarErrorEscritura() throws Exception {
        CSVListaPersonal csv = new CSVListaPersonal();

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

        File fichero = tempDir.resolve("personal_error.csv").toFile();

        FileWriter fw = new FileWriter(fichero);
        fw.close();

        assertThrows(RuntimeException.class, () -> csv.grabar(lista, fw));
    }

    // CP1: fichero vacío
    @Test
    void cargarFicheroVacio() throws Exception {
        CSVListaPersonal csv = new CSVListaPersonal();

        File fichero = tempDir.resolve("personal_vacio.csv").toFile();

        FileWriter fw = new FileWriter(fichero);
        fw.close();

        FileReader fr = new FileReader(fichero);
        List<IPersonal> listaCargada = csv.cargar(fr);
        fr.close();

        assertNotNull(listaCargada);
        assertEquals(0, listaCargada.size());
    }

    // CP2: fichero con al menos un personal
    @Test
    void cargarFicheroConPersonal() throws Exception {
        CSVListaPersonal csv = new CSVListaPersonal();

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
        csv.grabar(lista, fw);
        fw.close();

        FileReader fr = new FileReader(fichero);
        List<IPersonal> listaCargada = csv.cargar(fr);
        fr.close();

        assertNotNull(listaCargada);
        assertEquals(1, listaCargada.size());
        assertEquals("ana.garcia@upm.es", listaCargada.get(0).getCorreo());
    }
}