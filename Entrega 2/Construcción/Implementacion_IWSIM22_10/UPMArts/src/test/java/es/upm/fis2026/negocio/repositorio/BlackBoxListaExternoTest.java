package es.upm.fis2026.negocio.repositorio;

import es.upm.fis2026.negocio.model.Externo;
import es.upm.fis2026.negocio.model.IExterno;
import es.upm.fis2026.persistencia.CSVListaExternos;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class BlackBoxListaExternoTest {

    private ListaExterno lista;
    private final String rutaFichero = "test_lista_externos_bb.csv";

    @BeforeEach
    void setUp() {
        lista = new ListaExterno(new ArrayList<>(), new CSVListaExternos());
        File f = new File(rutaFichero);
        if (f.exists()) {
            f.delete();
        }
    }

    private IExterno crearExternoValido() {
        return new Externo(
                "nick1234",
                "Ana Perez",
                "ana@correo.com",
                "Password123A",
                "12345678A",
                "1111222233334444"
        );
    }

    @Test
    void getExternos() {
        assertNotNull(lista.getExternos());
        assertEquals(0, lista.getExternos().size());

        lista.aniadirExterno(crearExternoValido());
        assertEquals(1, lista.getExternos().size());
    }

    @Test
    void aniadirExterno() {
        IExterno externo = crearExternoValido();

        lista.aniadirExterno(externo);

        assertEquals(1, lista.getExternos().size());
        assertEquals(externo, lista.getExternos().get(0));
    }

    @Test
    void grabar() throws Exception {
        FileWriter fw1 = new FileWriter(rutaFichero);
        assertDoesNotThrow(() -> lista.grabar(fw1));
        fw1.close();

        File fichero = new File(rutaFichero);
        assertTrue(fichero.exists());

        lista.aniadirExterno(crearExternoValido());

        FileWriter fw2 = new FileWriter(rutaFichero);
        assertDoesNotThrow(() -> lista.grabar(fw2));
        fw2.close();

        assertTrue(fichero.length() > 0);
    }

    @Test
    void cargar() throws Exception {
        lista.aniadirExterno(crearExternoValido());

        FileWriter fw = new FileWriter(rutaFichero);
        lista.grabar(fw);
        fw.close();

        ListaExterno listaCargada = new ListaExterno(new CSVListaExternos());
        FileReader fr = new FileReader(rutaFichero);
        listaCargada.cargar(fr);
        fr.close();

        assertEquals(1, listaCargada.getExternos().size());
        assertEquals("ana@correo.com", listaCargada.getExternos().get(0).getCorreo());
    }

    @Test
    void listaExternos() {
        assertEquals("", lista.listaExternos());

        lista.aniadirExterno(crearExternoValido());
        String resultado = lista.listaExternos();

        assertNotNull(resultado);
        assertFalse(resultado.isEmpty());
        assertTrue(resultado.contains("ana@correo.com"));
    }

    @Test
    void getExterno() {
        IExterno externo = crearExternoValido();
        lista.aniadirExterno(externo);

        IExterno resultado = lista.getExterno("ana@correo.com");

        assertNotNull(resultado);
        assertEquals("ana@correo.com", resultado.getCorreo());

        assertThrows(IllegalArgumentException.class, () -> lista.getExterno("noexiste@correo.com"));
        assertThrows(IllegalArgumentException.class, () -> lista.getExterno(null));
    }
}