package es.upm.fis2026.persistencia;

import es.upm.fis2026.negocio.model.IInstructor;
import es.upm.fis2026.negocio.model.Instructor;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WhiteBoxCSVListaInstructoresTest {

    private CSVListaInstructores csvLista;
    private IInstructor instructorValido;
    private String testFile;

    @BeforeEach
    void setUp() {
        csvLista = new CSVListaInstructores();
        instructorValido = new Instructor("prof1", "Maria Garcia", "maria@instructor.es", "pass123", "12345678Z", "ES1234567890123456789012");
        testFile = "test_instructores_temp.csv";
    }

    @AfterEach
    void tearDown() {
        new File(testFile).delete();
    }

    @Test
    void grabar_listaVacia_bucle0Iteraciones_noLanzaExcepcion() {
        List<IInstructor> listaVacia = new ArrayList<>();
        assertDoesNotThrow(() -> {
            try (FileWriter fw = new FileWriter(testFile)) {
                csvLista.grabar(listaVacia, fw);
            }
        });
    }

    @Test
    void grabar_listaConElementos_bucleItera_escribeTodos() {
        List<IInstructor> lista = new ArrayList<>();
        lista.add(instructorValido);
        assertDoesNotThrow(() -> {
            try (FileWriter fw = new FileWriter(testFile)) {
                csvLista.grabar(lista, fw);
            }
        });
        File archivo = new File(testFile);
        assertTrue(archivo.exists());
        assertTrue(archivo.length() > 0);
    }

    @Test
    void grabar_listaConMultiplesElementos_bucleItera_escribeTodos() {
        Instructor instructor2 = new Instructor("prof2", "Juan Perez", "juan@instructor.es", "pass456", "87654321B", "ES9876543210987654321098");
        List<IInstructor> lista = new ArrayList<>();
        lista.add(instructorValido);
        lista.add(instructor2);
        assertDoesNotThrow(() -> {
            try (FileWriter fw = new FileWriter(testFile)) {
                csvLista.grabar(lista, fw);
            }
        });

        File archivo = new File(testFile);
        assertTrue(archivo.exists());

        try (BufferedReader br = new BufferedReader(new FileReader(testFile))) {
            String linea1 = br.readLine();
            String linea2 = br.readLine();
            assertNotNull(linea1);
            assertNotNull(linea2);
            assertTrue(linea1.contains("maria@instructor.es"));
            assertTrue(linea2.contains("juan@instructor.es"));
        } catch (IOException e) {
            fail("Error al leer el archivo de prueba");
        }
    }

    @Test
    void grabar_FileNotFoundException_lanzaFileNotFoundException() {
        List<IInstructor> lista = new ArrayList<>();
        lista.add(instructorValido);
        String rutaInvalida = "C:\\ruta_invalida_no_existe\\archivo.csv";
        // La excepción se lanza al crear FileWriter
        assertThrows(FileNotFoundException.class, () -> {
            try (FileWriter fw = new FileWriter(rutaInvalida)) {
                csvLista.grabar(lista, fw);
            }
        });
    }

    @Test
    void cargar_archivoVacio_bucle0Iteraciones_devuelveListaVacia() throws Exception {
        try (FileWriter fw = new FileWriter(testFile)) {
            // Archivo vacío
        }
        List<IInstructor> resultado;
        try (FileReader fr = new FileReader(testFile)) {
            resultado = csvLista.cargar(fr);
        }
        assertNotNull(resultado);
        assertTrue(resultado.isEmpty());
    }

    @Test
    void cargar_archivoConUnRegistro_bucle1Iteracion_devuelveListaConUnElemento() throws Exception {
        List<IInstructor> listaOriginal = new ArrayList<>();
        listaOriginal.add(instructorValido);
        try (FileWriter fw = new FileWriter(testFile)) {
            csvLista.grabar(listaOriginal, fw);
        }
        List<IInstructor> resultado;
        try (FileReader fr = new FileReader(testFile)) {
            resultado = csvLista.cargar(fr);
        }
        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals(instructorValido.getCorreo(), resultado.get(0).getCorreo());
    }

    @Test
    void cargar_archivoConMultiplesRegistros_bucleNIteraciones_devuelveListaConNElementos() throws Exception {
        Instructor instructor2 = new Instructor("prof2", "Juan Perez", "juan@instructor.es", "pass456", "87654321B", "ES9876543210987654321098");
        List<IInstructor> listaOriginal = new ArrayList<>();
        listaOriginal.add(instructorValido);
        listaOriginal.add(instructor2);
        try (FileWriter fw = new FileWriter(testFile)) {
            csvLista.grabar(listaOriginal, fw);
        }
        List<IInstructor> resultado;
        try (FileReader fr = new FileReader(testFile)) {
            resultado = csvLista.cargar(fr);
        }
        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        boolean encontrado1 = false;
        boolean encontrado2 = false;
        for (IInstructor instructor : resultado) {
            if (instructor.getCorreo().equals("maria@instructor.es")) encontrado1 = true;
            if (instructor.getCorreo().equals("juan@instructor.es")) encontrado2 = true;
        }
        assertTrue(encontrado1);
        assertTrue(encontrado2);
    }

    @Test
    void cargar_archivoNoExistente_lanzaFileNotFoundException() {
        String archivoNoExistente = "archivo_que_no_existe_123456.csv";
        // La excepción se lanza al crear FileReader
        assertThrows(FileNotFoundException.class, () -> {
            try (FileReader fr = new FileReader(archivoNoExistente)) {
                csvLista.cargar(fr);
            }
        });
    }
}