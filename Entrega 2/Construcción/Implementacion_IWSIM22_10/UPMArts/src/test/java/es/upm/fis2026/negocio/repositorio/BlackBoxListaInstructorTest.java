package es.upm.fis2026.negocio.repositorio;

import es.upm.fis2026.negocio.model.IInstructor;
import es.upm.fis2026.negocio.model.Instructor;
import es.upm.fis2026.persistencia.ICSVListaInstructores;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BlackBoxListaInstructorTest {

    private ListaInstructor lista;
    private IInstructor instructorValido;

    @BeforeEach
    void setUp() {
        // 1. ESTABLECER CONTEXTO
        lista = new ListaInstructor();
        instructorValido = new Instructor("prof1", "Maria Garcia", "maria@instructor.es", "pass123", "12345678Z", "ES1234567890123456789012");
    }

    // Devuelve la lista de instructores, siempre devuelve una lista (no null)
    @Test
    void getInstructores_siempreDevuelveListaNoNull() {
        List<IInstructor> resultado = lista.getInstructores();
        assertNotNull(resultado);
    }

    @Test
    void getInstructores_conInstructores_contieneLosElementos() {
        lista.aniadirInstructor(instructorValido);
        int tamanioEsperado = 1;
        List<IInstructor> resultado = lista.getInstructores();
        assertEquals(tamanioEsperado, resultado.size());
        assertSame(instructorValido, resultado.get(0));
    }

    @Test
    void setInstructores_listaValida_asignaCorrectamente() {
        // lista no null
        List<IInstructor> nuevaLista = new ArrayList<>();
        nuevaLista.add(instructorValido);
        lista.setInstructores(nuevaLista);
        assertEquals(1, lista.getInstructores().size());
        assertSame(instructorValido, lista.getInstructores().get(0));
    }

    @Test
    void setInstructores_listaNull_lanzaExcepcion() {
        // lista null
        assertThrows(IllegalArgumentException.class, () -> lista.setInstructores(null));
    }

    //Devuelve el gestor CSV, siempre devuelve un objeto (no null)
    @Test
    void getCsvInstructores_siempreDevuelveObjetoNoNull() {
        Object resultado = lista.getCsvInstructores();
        assertNotNull(resultado);
    }

    @Test
    void setCsvInstructores_csvValido_asignaCorrectamente() {
        //csv no null
        ICSVListaInstructores nuevoCsv = new MockCSVListaInstructores();
        lista.setCsvInstructores(nuevoCsv);
        assertSame(nuevoCsv, lista.getCsvInstructores());
    }

    @Test
    void setCsvInstructores_csvNull_lanzaExcepcion() {
        // csv null
        assertThrows(IllegalArgumentException.class, () -> lista.setCsvInstructores(null));
    }

    @Test
    void aniadirInstructor_valido_seAnadeALaLista() {
        //instructor no null
        int tamanioInicial = lista.getInstructores().size();
        int tamanioEsperado = tamanioInicial + 1;
        lista.aniadirInstructor(instructorValido);
        assertEquals(tamanioEsperado, lista.getInstructores().size());
        assertSame(instructorValido, lista.getInstructores().get(tamanioInicial));
    }

    @Test
    void aniadirInstructor_null_lanzaExcepcion() {
        // instructor null
        assertThrows(IllegalArgumentException.class, () -> lista.aniadirInstructor(null));
    }

    @Test
    void aniadirInstructor_multiple_seAnadenTodos() {
        // múltiples instructores
        Instructor instructor2 = new Instructor("prof2", "Juan Perez", "juan@instructor.es", "pass456", "87654321B", "ES9876543210987654321098");
        int tamanioEsperado = 2;
        lista.aniadirInstructor(instructorValido);
        lista.aniadirInstructor(instructor2);
        assertEquals(tamanioEsperado, lista.getInstructores().size());
    }

    @Test
    void grabar_listaVacia_noLanzaExcepcion() {
        // lista vacía
        assertDoesNotThrow(() -> {lista.grabar(new FileWriter("test_grabar_vacio.csv"));});
    }

    @Test
    void grabar_listaConElementos_noLanzaExcepcion() {
        // lista con elementos
        lista.aniadirInstructor(instructorValido);
        assertDoesNotThrow(() -> {lista.grabar(new FileWriter("test_grabar_contenido.csv"));});
    }

    @Test
    void cargar_archivoExistente_noLanzaExcepcion() throws Exception {
        String testFile = "test_instructores_temp.csv";
        // Crear una lista con un instructor y guardarla
        ListaInstructor listaOriginal = new ListaInstructor();
        listaOriginal.aniadirInstructor(instructorValido);
        try (FileWriter fw = new FileWriter(testFile)) {
            listaOriginal.grabar(fw);
        }
        // Cargar desde el archivo
        ListaInstructor listaCargada = new ListaInstructor();
        try (FileReader fr = new FileReader(testFile)) {
            listaCargada.cargar(fr);
        }
        assertEquals(1, listaCargada.getInstructores().size());
        assertEquals(instructorValido.getCorreo(),
                listaCargada.getInstructores().get(0).getCorreo());
        // Borrar archivo temporal
        new java.io.File(testFile).delete();
    }

    @Test
    void cargar_archivoVacio_noLanzaExcepcion() throws Exception {
        // Crear archivo vacío
        String testFile = "test_instructores_vacio.csv";
        new FileWriter(testFile).close();
        ListaInstructor listaCargada = new ListaInstructor();
        try (FileReader fr = new FileReader(testFile)) {
            listaCargada.cargar(fr);
        }
        assertTrue(listaCargada.getInstructores().isEmpty());
        // Borrar archivo temporal
        new java.io.File(testFile).delete();
    }

    @Test
    void listaInstructores_listaVacia_devuelveCadenaVacia() {
        // 0 elementos
        String esperado = "";
        String resultado = lista.listaInstructores();
        assertEquals(esperado, resultado);
    }

    @Test
    void listaInstructores_unInstructor_devuelveCadenaConDatos() {
        // 1 elemento
        lista.aniadirInstructor(instructorValido);
        String correoEsperado = "maria@instructor.es";
        String resultado = lista.listaInstructores();
        assertNotNull(resultado);
        assertFalse(resultado.isEmpty());
        assertTrue(resultado.contains(correoEsperado));
    }

    @Test
    void listaInstructores_variosInstructores_devuelveCadenaConTodos() {
        // N elementos (N=2)
        Instructor instructor2 = new Instructor("prof2", "Juan Perez", "juan@instructor.es", "pass456", "87654321B", "ES9876543210987654321098");
        lista.aniadirInstructor(instructorValido);
        lista.aniadirInstructor(instructor2);
        String resultado = lista.listaInstructores();
        assertTrue(resultado.contains("maria@instructor.es"));
        assertTrue(resultado.contains("juan@instructor.es"));
    }

    @Test
    void getInstructor_correoExiste_devuelveInstructor() {
        // correo existe
        lista.aniadirInstructor(instructorValido);
        String correoBuscar = "maria@instructor.es";
        IInstructor resultado = lista.getInstructor(correoBuscar);
        assertNotNull(resultado);
        assertEquals(correoBuscar, resultado.getCorreo());
    }

    @Test
    void getInstructor_correoNoExiste_lanzaExcepcion() {
        // correo no existe
        lista.aniadirInstructor(instructorValido);
        String correoNoExiste = "noexiste@instructor.es";
        assertThrows(IllegalArgumentException.class, () -> lista.getInstructor(correoNoExiste));
    }

    @Test
    void getInstructor_correoNull_lanzaExcepcion() {
        // correo null
        assertThrows(IllegalArgumentException.class, () -> lista.getInstructor(null));
    }

    @Test
    void getInstructor_correoVacio_lanzaExcepcion() {
        // correo vacío
        assertThrows(IllegalArgumentException.class, () -> lista.getInstructor(""));
    }

    @Test
    void getInstructor_listaVacia_lanzaExcepcion() {
        // lista vacía
        assertThrows(IllegalArgumentException.class, () -> lista.getInstructor("cualquier@instructor.es"));
    }
}

/**
 * CLASE MOCK para pruebas de caja negra
 * Simula el comportamiento de ICSVListaInstructores sin usar archivos reales
 */
class MockCSVListaInstructores implements ICSVListaInstructores {

    @Override
    public void grabar(List<IInstructor> list, FileWriter fw) {
        // Mock - no realiza ninguna operación real
    }

    @Override
    public List<IInstructor> cargar(FileReader fr) {
        // Mock - devuelve lista vacía
        return new ArrayList<>();
    }
}