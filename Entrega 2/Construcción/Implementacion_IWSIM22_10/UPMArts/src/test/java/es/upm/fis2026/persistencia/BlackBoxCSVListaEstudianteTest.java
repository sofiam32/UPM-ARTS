package es.upm.fis2026.persistencia;

import es.upm.fis2026.negocio.model.Estudiante;
import es.upm.fis2026.negocio.model.IEstudiante;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BlackBoxCSVListaEstudianteTest {

    private CSVListaEstudiante csvPersistencia;
    private File tempFile;
    private List<IEstudiante> listaOriginal;

    @BeforeEach
    void setUp() throws Exception {
        csvPersistencia = new CSVListaEstudiante();
        tempFile = File.createTempFile("testEstudiantes", ".csv");
        tempFile.deleteOnExit();

        listaOriginal = new ArrayList<>();
        listaOriginal.add(new Estudiante("carlos1", "Carlos", "carlos@alumnos.upm.es", "Pass1", "12345678Z", "1234123412341234", "M1"));
    }

    @Test
    void grabarFichero() {
        assertDoesNotThrow(() -> {
            FileWriter fw = new FileWriter(tempFile);
            csvPersistencia.grabarFichero(listaOriginal, fw);
        });
        assertTrue(tempFile.length() > 0);
    }

    @Test
    void cargarFichero() throws Exception {
        FileWriter fw = new FileWriter(tempFile);
        csvPersistencia.grabarFichero(listaOriginal, fw);

        FileReader fr = new FileReader(tempFile);
        List<IEstudiante> cargados = csvPersistencia.cargarFichero(fr);

        assertEquals(1, cargados.size());
        assertEquals("carlos@alumnos.upm.es", cargados.get(0).getCorreo());
    }
}