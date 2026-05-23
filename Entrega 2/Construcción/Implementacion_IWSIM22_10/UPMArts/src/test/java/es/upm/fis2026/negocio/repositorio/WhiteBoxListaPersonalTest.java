package es.upm.fis2026.negocio.repositorio;

import es.upm.fis2026.negocio.model.Estudiante;
import es.upm.fis2026.negocio.model.IEstudiante;
import es.upm.fis2026.negocio.model.IPersonal;
import es.upm.fis2026.negocio.model.Personal;
import es.upm.fis2026.persistencia.CSVListaEstudiante;
import es.upm.fis2026.persistencia.CSVListaPersonal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Field;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class WhiteBoxListaPersonalTest {

    // CP1: correo == null -> IllegalArgumentException
    @Test
    void getPersonalCorreoNull() {

        // PREPARAMOS EL SETUP PARA EL TEST
        ListaPersonal listaPersonal = new ListaPersonal();

        // EJECUTAMOS EL TEST
        IllegalArgumentException excepcion = assertThrows(
                IllegalArgumentException.class,
                () -> listaPersonal.getPersonal(null)
        );

        assertEquals("El correo no puede ser null", excepcion.getMessage());
    }

    // CP2: listaPersonal == null -> IllegalStateException
    @Test
    void getPersonalListaNull() throws Exception {

        // PREPARAMOS EL SETUP PARA EL TEST

        ListaPersonal listaPersonal = new ListaPersonal();

        // DEJAMOS TODO PREPARADO PARA EJECUTAR EL TEST

        Field campoLista = ListaPersonal.class.getDeclaredField("listaPersonal");
        campoLista.setAccessible(true);
        campoLista.set(listaPersonal, null);

        // EJECUTAMOS EL TEST

        IllegalStateException excepcion = assertThrows(
                IllegalStateException.class,
                () -> listaPersonal.getPersonal("david@upm.es")
        );

        assertEquals("La lista de personal no ha sido inicializada", excepcion.getMessage());
    }

    // CP3: listaPersonal está vacía -> IllegalArgumentException
    @Test
    void getPersonalListaVacia() {

        ListaPersonal listaPersonal = new ListaPersonal();

        IllegalArgumentException excepcion = assertThrows(
                IllegalArgumentException.class,
                () -> listaPersonal.getPersonal("david@upm.es")
        );

        assertEquals(
                "No existe ningún personal con correo: upm.es",
                excepcion.getMessage()
        );
    }

    // CP4: existe un personal con el mismo correo -> devuelve ese Personal
    @Test
    void getPersonalConMismoCorreo() {

        ListaPersonal listaPersonal = new ListaPersonal();

        Personal personal1 = new Personal(
                "david77",
                "David García",
                "david@upm.es",
                "Pass1234",
                "12345678Z",
                "4111111111111111",
                "5"
        );

        listaPersonal.aniadirPersonal(personal1);

        IPersonal resultado = listaPersonal.getPersonal("david@upm.es");

        assertNotNull(resultado);
        assertEquals(personal1, resultado);
        assertEquals("david@upm.es", resultado.getCorreo());
    }

    // CP5: hay personal, pero ninguno tiene el correo buscado -> IllegalArgumentException
    @Test
    void getPersonalSinMismoCorreo() {

        ListaPersonal listaPersonal = new ListaPersonal();

        Personal personal1 = new Personal(
                "david77",
                "David García",
                "otro@upm.es",
                "Pass1234",
                "12345678Z",
                "4111111111111111",
                "5"
        );

        listaPersonal.aniadirPersonal(personal1);

        IllegalArgumentException excepcion = assertThrows(
                IllegalArgumentException.class,
                () -> listaPersonal.getPersonal("david@upm.es")
        );

        assertEquals(
                "No existe ningún personal con correo: david@upm.es",
                excepcion.getMessage()
        );
    }

    // CP6: personal == null
    @Test
    void aniadirPersonalNull() {
        ListaPersonal listaPersonal = new ListaPersonal();

        IllegalArgumentException excepcion = assertThrows(
                IllegalArgumentException.class,
                () -> listaPersonal.aniadirPersonal(null)
        );

        assertEquals("El personal no puede ser null", excepcion.getMessage());
    }

    // CP7: personal != null
    @Test
    void aniadirPersonalValido() {
        ListaPersonal listaPersonal = new ListaPersonal();

        Personal personal1 = new Personal(
                "ana92",
                "Ana García",
                "ana.garcia@upm.es",
                "Pass1234",
                "12345678Z",
                "4111111111111111",
                "5"
        );

        listaPersonal.aniadirPersonal(personal1);

        assertTrue(listaPersonal.getListaPersonal().contains(personal1));
    }
}