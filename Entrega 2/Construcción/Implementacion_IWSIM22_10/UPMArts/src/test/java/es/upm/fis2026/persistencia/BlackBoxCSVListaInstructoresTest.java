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

class BlackBoxCSVListaInstructoresTest {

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
    void grabar_listaVacia_creaArchivoVacio() {
        List<IInstructor> listaVacia = new ArrayList<>();
        assertDoesNotThrow(() -> {
            try (FileWriter fw = new FileWriter(testFile)) {
                csvLista.grabar(listaVacia, fw);
            }
        });
        File archivo = new File(testFile);
        assertTrue(archivo.exists());
        assertEquals(0, archivo.length());
    }

    @Test
    void grabar_listaConUnElemento_creaArchivoConUnRegistro() {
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
        try (BufferedReader br = new BufferedReader(new FileReader(testFile))) {
            String linea = br.readLine();
            assertNotNull(linea);
            assertTrue(linea.contains("maria@instructor.es"));
            assertNull(br.readLine());
        } catch (IOException e) {
            fail("Error al leer el archivo de prueba");
        }
    }

    @Test
    void grabar_listaConMultiplesElementos_creaArchivoConMultiplesRegistros() {
        Instructor instructor2 = new Instructor("prof2", "Juan Perez", "juan@instructor.es", "pass456", "87654321B", "ES9876543210987654321098"
        );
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
        assertTrue(archivo.length() > 0);
        try (BufferedReader br = new BufferedReader(new FileReader(testFile))) {
            String linea1 = br.readLine();
            String linea2 = br.readLine();
            assertNotNull(linea1);
            assertNotNull(linea2);
            assertTrue(linea1.contains("maria@instructor.es"));
            assertTrue(linea2.contains("juan@instructor.es"));
            assertNull(br.readLine());
        } catch (IOException e) {
            fail("Error al leer el archivo de prueba");
        }
    }

    @Test
    void grabar_listaNull_esperaNullPointerException() {
        List<IInstructor> listaNull = null;
        assertThrows(NullPointerException.class, () -> {
            try (FileWriter fw = new FileWriter(testFile)) {
                csvLista.grabar(listaNull, fw);
            }
        });
    }

    @Test
    void grabar_fileWriterNull_esperaNullPointerException() {
        List<IInstructor> lista = new ArrayList<>();
        lista.add(instructorValido);
        assertThrows(NullPointerException.class, () -> {
            csvLista.grabar(lista, null);
        });
    }

    @Test
    void grabar_rutaInvalida_lanzaFileNotFoundException() {
        List<IInstructor> lista = new ArrayList<>();
        lista.add(instructorValido);
        String rutaInvalida = "C:\\ruta_invalida_no_existe\\archivo.csv";
        assertThrows(FileNotFoundException.class, () -> {
            try (FileWriter fw = new FileWriter(rutaInvalida)) {
                csvLista.grabar(lista, fw);
            }
        });
    }

    @Test
    void cargar_archivoVacio_devuelveListaVacia() throws Exception {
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
    void cargar_archivoConUnRegistro_devuelveListaConUnElemento() throws Exception {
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
        assertEquals(instructorValido.getDni(), resultado.get(0).getDni());
    }

    @Test
    void cargar_archivoConMultiplesRegistros_devuelveListaConMultiplesElementos() throws Exception {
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
        boolean encontradoMaria = false;
        boolean encontradoJuan = false;
        for (IInstructor instructor : resultado) {
            if (instructor.getCorreo().equals("maria@instructor.es")) encontradoMaria = true;
            if (instructor.getCorreo().equals("juan@instructor.es")) encontradoJuan = true;
        }
        assertTrue(encontradoMaria);
        assertTrue(encontradoJuan);
    }

    @Test
    void cargar_archivoNoExistente_lanzaFileNotFoundException() {
        String archivoNoExistente = "archivo_que_no_existe_123456.csv";
        assertThrows(FileNotFoundException.class, () -> {
            try (FileReader fr = new FileReader(archivoNoExistente)) {
                csvLista.cargar(fr);
            }
        });
    }

    @Test
    void cargar_archivoConFormatoIncorrecto_lanzaRuntimeException() throws Exception {
        // Crear archivo con línea corrupta
        try (FileWriter fw = new FileWriter(testFile)) {
            fw.write("linea corrupta sin el formato correcto\n");
        }
        assertThrows(RuntimeException.class, () -> {
            try (FileReader fr = new FileReader(testFile)) {
                csvLista.cargar(fr);
            }
        });
    }

    @Test
    void cargar_archivoConMezclaLineaCorruptaYLineaValida_lanzaRuntimeException() throws Exception {
        // Crear archivo con línea corrupta + línea válida
        try (FileWriter fw = new FileWriter(testFile)) {
            fw.write("linea corrupta sin el formato correcto\n");
            // Escribir instructor válido después de la línea corrupta
            List<IInstructor> lista = new ArrayList<>();
            lista.add(instructorValido);
            csvLista.grabar(lista, fw);
        }
        // Lanza excepción al encontrar la primera línea corrupta
        assertThrows(RuntimeException.class, () -> {
            try (FileReader fr = new FileReader(testFile)) {
                csvLista.cargar(fr);
            }
        });
    }

    @Test
    void cargar_fileReaderNull_esperaNullPointerException() {
        assertThrows(NullPointerException.class, () -> {
            csvLista.cargar(null);
        });
    }
}