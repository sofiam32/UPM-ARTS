package es.upm.fis2026.negocio.repositorio;

import es.upm.fis2026.negocio.model.Estudiante;
import es.upm.fis2026.negocio.model.IEstudiante;
import es.upm.fis2026.persistencia.ICSVListaEstudiante;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BlackBoxListaEstudianteTest {

    private ListaEstudiante listaEstudiante;
    private IEstudiante estudianteMock;

    @BeforeEach
    void setUp() {
        // Stub para no escribir en disco real durante las pruebas unitarias
        ICSVListaEstudiante csvStub = new ICSVListaEstudiante() {
            @Override public void grabarFichero(List<IEstudiante> list, FileWriter fw) {}
            @Override public List<IEstudiante> cargarFichero(FileReader fr) { return new ArrayList<>(); }
        };

        listaEstudiante = new ListaEstudiante(csvStub);

        // Datos milimétricos que superan TODAS tus validaciones
        estudianteMock = new Estudiante(
                "juan99",
                "Juan Perez",
                "juan@alumnos.upm.es",
                "Pass123",
                "12345678A",         // Exactamente 8 números y 1 letra
                "1234567890123456",  // Exactamente 16 dígitos
                "MAT-001"
        );
    }

    @Test
    void aniadirEstudiante() {
        // Caso 1: Añadir un estudiante válido
        assertDoesNotThrow(() -> listaEstudiante.aniadirEstudiante(estudianteMock));
        assertEquals(1, listaEstudiante.getEstudiantes().size());

        // Caso 2: Intentar añadir un estudiante nulo
        assertThrows(NullPointerException.class, () -> listaEstudiante.aniadirEstudiante(null));
    }

    @Test
    void getEstudiante() {
        listaEstudiante.aniadirEstudiante(estudianteMock);

        // Caso 1: Buscar un estudiante que existe
        IEstudiante encontrado = assertDoesNotThrow(() -> listaEstudiante.getEstudiante("juan@alumnos.upm.es"));
        assertNotNull(encontrado);
        assertEquals("juan@alumnos.upm.es", encontrado.getCorreo());

        // Caso 2: Buscar un estudiante que NO existe
        assertThrows(RuntimeException.class, () -> listaEstudiante.getEstudiante("falso@alumnos.upm.es"));
    }

    @Test
    void mostrarEstudiantes() {
        assertEquals("", listaEstudiante.mostrarEstudiantes());
        listaEstudiante.aniadirEstudiante(estudianteMock);
        assertTrue(listaEstudiante.mostrarEstudiantes().contains("juan@alumnos.upm.es"));
    }

    @Test
    void grabar() {
        assertDoesNotThrow(() -> {
            java.io.File tempFile = java.io.File.createTempFile("bb_dummy", ".csv");
            tempFile.deleteOnExit();
            java.io.FileWriter fw = new java.io.FileWriter(tempFile);
            listaEstudiante.grabar(fw);
            fw.close();
        });
    }

    @Test
    void cargar() {
        assertDoesNotThrow(() -> {
            java.io.File tempFile = java.io.File.createTempFile("bb_dummy", ".csv");
            tempFile.deleteOnExit();
            java.io.FileReader fr = new java.io.FileReader(tempFile);
            listaEstudiante.cargar(fr);
            fr.close();
        });
    }

    @Test
    void getEstudiantes() {
        assertNotNull(listaEstudiante.getEstudiantes());
        assertEquals(0, listaEstudiante.getEstudiantes().size());
        listaEstudiante.aniadirEstudiante(estudianteMock);
        assertEquals(1, listaEstudiante.getEstudiantes().size());
    }
}