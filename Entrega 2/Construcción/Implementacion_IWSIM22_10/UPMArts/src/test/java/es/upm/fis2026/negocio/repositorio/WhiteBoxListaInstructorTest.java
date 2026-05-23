package es.upm.fis2026.negocio.repositorio;

import es.upm.fis2026.negocio.model.IInstructor;
import es.upm.fis2026.negocio.model.Instructor;
import es.upm.fis2026.persistencia.ICSVListaInstructores;
import es.upm.fis2026.persistencia.CSVListaInstructores;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WhiteBoxListaInstructorTest {

    private ListaInstructor lista;
    private IInstructor instructor1;
    private IInstructor instructor2;

    @BeforeEach
    void setUp() {
        lista = new ListaInstructor();
        instructor1 = new Instructor("ana123", "Ana Lopez", "ana@instructor.es", "pass1", "12345678Z", "ES1234567890123456789012");
        instructor2 = new Instructor("juan456", "Juan Garcia", "juan@instructor.es", "pass2", "87654321A", "ES9876543210987654321098");
    }

    @Test
    void aniadirInstructor_CaminoExitoso() {
        int tamanioInicial = lista.getInstructores().size();
        int tamanioEsperado = tamanioInicial + 1;
        lista.aniadirInstructor(instructor1);
        assertEquals(tamanioEsperado, lista.getInstructores().size());
        assertSame(instructor1, lista.getInstructores().get(tamanioInicial));
    }

    @Test
    void aniadirInstructor_CaminoNull() {
        assertThrows(IllegalArgumentException.class, () -> lista.aniadirInstructor(null));
    }

    @Test
    void getInstructor_CaminoCorreoNull() {
        lista.aniadirInstructor(instructor1);
        assertThrows(IllegalArgumentException.class, () -> lista.getInstructor(null));
    }

    @Test
    void getInstructor_CaminoEncuentra() {
        lista.aniadirInstructor(instructor1);
        String correoBuscar = "ana@instructor.es";
        IInstructor encontrado = lista.getInstructor(correoBuscar);
        assertNotNull(encontrado);
        assertEquals(correoBuscar, encontrado.getCorreo());
        assertSame(instructor1, encontrado);
    }

    @Test
    void getInstructor_CaminoNoEncuentra() {
        lista.aniadirInstructor(instructor1);
        String correoNoExiste = "noexiste@instructor.es";
        assertThrows(IllegalArgumentException.class, () -> lista.getInstructor(correoNoExiste));
    }

    @Test
    void getInstructor_RecorreTodoBucle() {
        Instructor instructor3 = new Instructor("luis789", "Luis Perez", "luis@instructor.es", "pass3", "11111111B", "ES1111111111111111111111");
        lista.aniadirInstructor(instructor1);
        lista.aniadirInstructor(instructor2);
        lista.aniadirInstructor(instructor3);
        String correoBuscar = "luis@instructor.es";
        IInstructor encontrado = lista.getInstructor(correoBuscar);
        assertNotNull(encontrado);
        assertEquals(correoBuscar, encontrado.getCorreo());
        assertSame(instructor3, encontrado);
    }

    @Test
    void setInstructores_CaminoExitoso() {
        List<IInstructor> nuevaLista = new ArrayList<>();
        nuevaLista.add(instructor1);
        lista.setInstructores(nuevaLista);
        assertSame(nuevaLista, lista.getInstructores());
    }

    @Test
    void setInstructores_CaminoNull() {
        assertThrows(IllegalArgumentException.class, () -> lista.setInstructores(null));
    }

    @Test
    void setCsvInstructores_CaminoExitoso() {
        ICSVListaInstructores nuevoCsv = new CSVListaInstructores();
        lista.setCsvInstructores(nuevoCsv);
        assertSame(nuevoCsv, lista.getCsvInstructores());
    }

    @Test
    void setCsvInstructores_CaminoNull() {
        assertThrows(IllegalArgumentException.class, () -> lista.setCsvInstructores(null));
    }

    @Test
    void listaInstructores_CaminoListaVacia() {
        String esperado = "";
        String resultado = lista.listaInstructores();
        assertEquals(esperado, resultado);
    }

    @Test
    void listaInstructores_CaminoConElementos() {
        lista.aniadirInstructor(instructor1);
        String correoEsperado = "ana@instructor.es";
        String resultado = lista.listaInstructores();
        assertNotNull(resultado);
        assertFalse(resultado.isEmpty());
        assertTrue(resultado.contains(correoEsperado));
    }

    @Test
    void getInstructor_ListaNullPorReflexion_LanzaExcepcion() throws Exception {
        Field campo = ListaInstructor.class.getDeclaredField("instructores");
        campo.setAccessible(true);
        campo.set(lista, null);
        assertThrows(IllegalStateException.class, () -> lista.getInstructor("cualquier@correo.com"));
    }
}