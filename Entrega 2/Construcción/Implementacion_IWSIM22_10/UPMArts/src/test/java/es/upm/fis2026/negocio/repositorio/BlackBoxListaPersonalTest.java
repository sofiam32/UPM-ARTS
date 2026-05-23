package es.upm.fis2026.negocio.repositorio;

import es.upm.fis2026.negocio.model.IPersonal;
import es.upm.fis2026.negocio.model.Personal;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Field;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class BlackBoxListaPersonalTest {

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

    @Test
    void getListaPersonal() throws Exception {
        ListaPersonal listaPersonal = new ListaPersonal();

        assertNotNull(listaPersonal.getListaPersonal());
        assertTrue(listaPersonal.getListaPersonal().isEmpty());

        IPersonal personal1 = crearPersonal(
                "ana92",
                "Ana García",
                "ana.garcia@upm.es",
                "Pass1234",
                "12345678Z",
                "4111111111111111",
                "5"
        );

        listaPersonal.aniadirPersonal(personal1);

        assertNotNull(listaPersonal.getListaPersonal());
        assertEquals(1, listaPersonal.getListaPersonal().size());
        assertTrue(listaPersonal.getListaPersonal().contains(personal1));

        setCampo(listaPersonal, "listaPersonal", null);

        IllegalStateException excepcion = assertThrows(
                IllegalStateException.class,
                listaPersonal::getListaPersonal
        );

        assertEquals("La lista de personal no ha sido inicializada", excepcion.getMessage());
    }

    @Test
    void getPersonal() throws Exception {
        ListaPersonal listaPersonal = new ListaPersonal();

        IPersonal personal1 = crearPersonal(
                "ana92",
                "Ana García",
                "ana.garcia@upm.es",
                "Pass1234",
                "12345678Z",
                "4111111111111111",
                "5"
        );

        listaPersonal.aniadirPersonal(personal1);

        IPersonal resultado = listaPersonal.getPersonal("ana.garcia@upm.es");

        assertNotNull(resultado);
        assertEquals("ana.garcia@upm.es", resultado.getCorreo());

        assertThrows(Exception.class, () -> listaPersonal.getPersonal(null));

        assertThrows(Exception.class, () -> listaPersonal.getPersonal("noexiste@upm.es"));

        setCampo(listaPersonal, "listaPersonal", null);

        assertThrows(Exception.class, () -> listaPersonal.getPersonal("ana.garcia@upm.es"));
    }

    @Test
    void aniadirPersonal() throws Exception {
        ListaPersonal listaPersonal = new ListaPersonal();

        IPersonal personal1 = crearPersonal(
                "ana92",
                "Ana García",
                "ana.garcia@upm.es",
                "Pass1234",
                "12345678Z",
                "4111111111111111",
                "5"
        );

        IPersonal personal2 = crearPersonal(
                "luis77",
                "Luis Ruiz",
                "luis.ruiz@upm.es",
                "Pass5678",
                "11223344C",
                "5555555555554444",
                "12"
        );

        listaPersonal.aniadirPersonal(personal1);

        assertTrue(listaPersonal.getListaPersonal().contains(personal1));

        listaPersonal.aniadirPersonal(personal2);

        assertTrue(listaPersonal.getListaPersonal().contains(personal2));
        assertEquals(2, listaPersonal.getListaPersonal().size());

        ListaPersonal listaVacia = new ListaPersonal();

        assertThrows(Exception.class, () -> listaVacia.aniadirPersonal(null));

        ListaPersonal listaNull = new ListaPersonal();
        setCampo(listaNull, "listaPersonal", null);

        assertThrows(Exception.class, () -> listaNull.aniadirPersonal(personal1));
    }

    @Test
    void grabar() throws Exception {
        ListaPersonal listaPersonal = new ListaPersonal();

        File ficheroVacio = tempDir.resolve("personal_vacio.csv").toFile();
        FileWriter fwVacio = new FileWriter(ficheroVacio);

        assertDoesNotThrow(() -> listaPersonal.grabar(fwVacio));

        fwVacio.close();

        IPersonal personal1 = crearPersonal(
                "ana92",
                "Ana García",
                "ana.garcia@upm.es",
                "Pass1234",
                "12345678Z",
                "4111111111111111",
                "5"
        );

        listaPersonal.aniadirPersonal(personal1);

        File ficheroConDatos = tempDir.resolve("personal_datos.csv").toFile();
        FileWriter fwConDatos = new FileWriter(ficheroConDatos);

        assertDoesNotThrow(() -> listaPersonal.grabar(fwConDatos));

        fwConDatos.close();

        IllegalArgumentException excepcionFwNull = assertThrows(
                IllegalArgumentException.class,
                () -> listaPersonal.grabar(null)
        );

        assertEquals("El FileWriter no puede ser null", excepcionFwNull.getMessage());

        ListaPersonal listaCsvNull = new ListaPersonal();
        setCampo(listaCsvNull, "csvListaPersonal", null);

        File ficheroCsvNull = tempDir.resolve("personal_csv_null.csv").toFile();
        FileWriter fwCsvNull = new FileWriter(ficheroCsvNull);

        IllegalStateException excepcionCsvNull = assertThrows(
                IllegalStateException.class,
                () -> listaCsvNull.grabar(fwCsvNull)
        );

        assertEquals("El gestor CSV de personal no ha sido inicializado", excepcionCsvNull.getMessage());

        fwCsvNull.close();

        ListaPersonal listaInternaNull = new ListaPersonal();
        setCampo(listaInternaNull, "listaPersonal", null);

        File ficheroListaNull = tempDir.resolve("personal_lista_null.csv").toFile();
        FileWriter fwListaNull = new FileWriter(ficheroListaNull);

        IllegalStateException excepcionListaNull = assertThrows(
                IllegalStateException.class,
                () -> listaInternaNull.grabar(fwListaNull)
        );

        assertEquals("La lista de personal no ha sido inicializada", excepcionListaNull.getMessage());

        fwListaNull.close();
    }

    @Test
    void cargar() throws Exception {
        ListaPersonal listaPersonal = new ListaPersonal();

        File ficheroVacio = tempDir.resolve("personal_vacio.csv").toFile();
        FileWriter fwVacio = new FileWriter(ficheroVacio);
        fwVacio.close();

        FileReader frVacio = new FileReader(ficheroVacio);

        assertDoesNotThrow(() -> listaPersonal.cargar(frVacio));
        assertNotNull(listaPersonal.getListaPersonal());
        assertTrue(listaPersonal.getListaPersonal().isEmpty());

        frVacio.close();

        File ficheroConDatos = tempDir.resolve("personal_datos.csv").toFile();
        FileWriter fwConDatos = new FileWriter(ficheroConDatos);
        fwConDatos.write("ana92;Ana García;ana.garcia@upm.es;Pass1234;4111111111111111;12345678Z;5\n");
        fwConDatos.close();

        FileReader frConDatos = new FileReader(ficheroConDatos);

        assertDoesNotThrow(() -> listaPersonal.cargar(frConDatos));
        assertNotNull(listaPersonal.getListaPersonal());
        assertEquals(1, listaPersonal.getListaPersonal().size());
        assertEquals("ana.garcia@upm.es", listaPersonal.getListaPersonal().get(0).getCorreo());

        frConDatos.close();

        IllegalArgumentException excepcionFrNull = assertThrows(
                IllegalArgumentException.class,
                () -> listaPersonal.cargar(null)
        );

        assertEquals("El FileReader no puede ser null", excepcionFrNull.getMessage());

        ListaPersonal listaCsvNull = new ListaPersonal();
        setCampo(listaCsvNull, "csvListaPersonal", null);

        FileReader frCsvNull = new FileReader(ficheroConDatos);

        IllegalStateException excepcionCsvNull = assertThrows(
                IllegalStateException.class,
                () -> listaCsvNull.cargar(frCsvNull)
        );

        assertEquals("El gestor CSV de personal no ha sido inicializado", excepcionCsvNull.getMessage());

        frCsvNull.close();

        ListaPersonal listaInternaNull = new ListaPersonal();
        setCampo(listaInternaNull, "listaPersonal", null);

        FileReader frListaNull = new FileReader(ficheroConDatos);

        IllegalStateException excepcionListaNull = assertThrows(
                IllegalStateException.class,
                () -> listaInternaNull.cargar(frListaNull)
        );

        assertEquals("La lista de personal no ha sido inicializada", excepcionListaNull.getMessage());

        frListaNull.close();
    }

    @Test
    void mostrarPersonal() throws Exception {
        ListaPersonal listaPersonal = new ListaPersonal();

        String resultadoVacio = listaPersonal.mostrarPersonal();

        assertNotNull(resultadoVacio);
        assertTrue(resultadoVacio.isBlank());

        IPersonal personal1 = crearPersonal(
                "ana92",
                "Ana García",
                "ana.garcia@upm.es",
                "Pass1234",
                "12345678Z",
                "4111111111111111",
                "5"
        );

        listaPersonal.aniadirPersonal(personal1);

        String resultadoLleno = listaPersonal.mostrarPersonal();

        assertNotNull(resultadoLleno);
        assertFalse(resultadoLleno.isBlank());
        assertTrue(resultadoLleno.contains("Ana García") || resultadoLleno.contains("ana.garcia@upm.es"));

        setCampo(listaPersonal, "listaPersonal", null);

        IllegalStateException excepcion = assertThrows(
                IllegalStateException.class,
                listaPersonal::mostrarPersonal
        );

        assertEquals("La lista de personal no ha sido inicializada", excepcion.getMessage());
    }
}