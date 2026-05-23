package es.upm.fis2026.persistencia;

import es.upm.fis2026.negocio.model.Estudiante;
import es.upm.fis2026.negocio.model.IEstudiante;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WhiteBoxCSVListaEstudianteTest {

    @Test
    void grabarFichero() throws Exception {
        CSVListaEstudiante csv = new CSVListaEstudiante();
        File f = File.createTempFile("wb_test_out", ".csv");
        f.deleteOnExit();

        List<IEstudiante> lista = new ArrayList<>();

        // Camino 1: for vacío
        assertDoesNotThrow(() -> csv.grabarFichero(lista, new FileWriter(f)));

        // Camino 2: for con elementos
        lista.add(new Estudiante("marta2", "Marta", "marta@alumnos.upm.es", "Pass2", "87654321A", "9876987698769876", "M2"));
        assertDoesNotThrow(() -> csv.grabarFichero(lista, new FileWriter(f)));
    }

    @Test
    void cargarFichero() throws Exception {
        CSVListaEstudiante csv = new CSVListaEstudiante();
        File f = File.createTempFile("wb_test_in", ".csv");
        f.deleteOnExit();

        // Camino 1: Fichero vacío -> while es false
        List<IEstudiante> vacia = csv.cargarFichero(new FileReader(f));
        assertTrue(vacia.isEmpty());

        // Camino 2: Fichero con datos válidos separados por ";"
        FileWriter fw = new FileWriter(f);
        fw.write("marta2;Marta;marta@alumnos.upm.es;Pass2;87654321A;9876987698769876;M2\n");
        fw.close();

        List<IEstudiante> cargada = csv.cargarFichero(new FileReader(f));
        assertEquals(1, cargada.size());
        assertEquals("marta2", cargada.get(0).getNick());
    }
}