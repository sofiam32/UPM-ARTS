package es.upm.fis2026.negocio.repositorio;

import es.upm.fis2026.negocio.model.Estudiante;
import es.upm.fis2026.negocio.model.IEstudiante;
import es.upm.fis2026.persistencia.CSVListaEstudiante;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WhiteBoxListaEstudianteTest {

    private ListaEstudiante listaEstudiante;
    private IEstudiante est1;
    private IEstudiante est2;

    @BeforeEach
    void setUp() {
        listaEstudiante = new ListaEstudiante(new CSVListaEstudiante());

        // Estudiantes con datos rigurosamente válidos
        est1 = new Estudiante("ana88", "Ana Gomez", "ana@alumnos.upm.es", "Pass123", "87654321B", "1111222233334444", "MAT-002");
        est2 = new Estudiante("luis77", "Luis Ruiz", "luis@alumnos.upm.es", "Pass123", "11223344C", "5555666677778888", "MAT-003");
    }

    @Test
    void aniadirEstudiante() {
        // Camino 1: if (est == null) -> Lanza excepción
        assertThrows(NullPointerException.class, () -> listaEstudiante.aniadirEstudiante(null));

        // Camino 2: if es falso -> Añade a la lista
        listaEstudiante.aniadirEstudiante(est1);
        assertTrue(listaEstudiante.getEstudiantes().contains(est1));
    }

    @Test
    void getEstudiante() {
        // Camino 1: For no se ejecuta (lista vacía) -> Throw final
        assertThrows(RuntimeException.class, () -> listaEstudiante.getEstudiante("ana@alumnos.upm.es"));

        listaEstudiante.aniadirEstudiante(est1);
        listaEstudiante.aniadirEstudiante(est2);

        // Camino 2: For se ejecuta, if es true -> return e
        assertEquals(est2, listaEstudiante.getEstudiante("luis@alumnos.upm.es"));

        // Camino 3: For se ejecuta entero, if siempre false -> Throw final
        assertThrows(RuntimeException.class, () -> listaEstudiante.getEstudiante("otro@alumnos.upm.es"));
    }

    @Test
    void mostrarEstudiantes() {
        // Camino 1: Bucle for no se ejecuta
        assertEquals("", listaEstudiante.mostrarEstudiantes());

        // Camino 2: Bucle for se ejecuta
        listaEstudiante.aniadirEstudiante(est1);
        String resultado = listaEstudiante.mostrarEstudiantes();
        assertTrue(resultado.contains(est1.getNick()));
    }

    @Test
    void grabar() throws Exception {
        java.io.File tempFile = java.io.File.createTempFile("wb_dummy", ".csv");
        tempFile.deleteOnExit();
        java.io.FileWriter fw = new java.io.FileWriter(tempFile);
        assertDoesNotThrow(() -> listaEstudiante.grabar(fw));
        fw.close();
    }

    @Test
    void cargar() throws Exception {
        java.io.File tempFile = java.io.File.createTempFile("wb_dummy", ".csv");
        tempFile.deleteOnExit();
        java.io.FileReader fr = new java.io.FileReader(tempFile);
        assertDoesNotThrow(() -> listaEstudiante.cargar(fr));
        assertNotNull(listaEstudiante.getEstudiantes());
        fr.close();
    }

    @Test
    void getEstudiantes() {
        assertNotNull(listaEstudiante.getEstudiantes());
    }
}