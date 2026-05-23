package es.upm.fis2026.negocio.repositorio;

import es.upm.fis2026.negocio.model.Externo;
import es.upm.fis2026.negocio.model.IExterno;
import es.upm.fis2026.persistencia.CSVListaExternos;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WhiteBoxListaExternoTest {

    private final String rutaFichero = "test_lista_externos_wb.csv";

    @BeforeEach
    void limpiarFichero() {
        File f = new File(rutaFichero);
        if (f.exists()) {
            f.delete();
        }
    }

    private IExterno crearExterno(
            String nick,
            String nombre,
            String correo,
            String contrasenia,
            String dni,
            String tarjeta) {
        return new Externo(nick, nombre, correo, contrasenia, dni, tarjeta);
    }

    private void ponerExternosANull(ListaExterno lista) throws Exception {
        Field field = ListaExterno.class.getDeclaredField("externos");
        field.setAccessible(true);
        field.set(lista, null);
    }

    @Test
    void getExternos() throws Exception {
        List<IExterno> listaInicial = new ArrayList<>();
        ListaExterno lista = new ListaExterno(listaInicial, new CSVListaExternos());

        assertSame(listaInicial, lista.getExternos());

        lista.aniadirExterno(crearExterno(
                "nick1", "Ana", "ana@correo.com", "Password123A", "11111111A", "1111222233334444"
        ));
        assertEquals(1, lista.getExternos().size());

        ponerExternosANull(lista);
        assertNull(lista.getExternos());
    }

    @Test
    void aniadirExterno() throws Exception {
        ListaExterno lista = new ListaExterno(new CSVListaExternos());

        IExterno ex = crearExterno(
                "nick1", "Ana", "ana@correo.com", "Password123A", "11111111A", "1111222233334444"
        );
        lista.aniadirExterno(ex);
        assertEquals(1, lista.getExternos().size());

        assertThrows(NullPointerException.class, () -> lista.aniadirExterno(null));

        ponerExternosANull(lista);
        assertThrows(NullPointerException.class, () -> lista.aniadirExterno(ex));
    }

    @Test
    void grabar() throws Exception {
        ListaExterno lista = new ListaExterno(new CSVListaExternos());

        FileWriter fw = new FileWriter(rutaFichero);
        lista.grabar(fw);
        fw.close();

        File fichero = new File(rutaFichero);
        assertTrue(fichero.exists());

        lista.aniadirExterno(crearExterno(
                "nick1", "Ana", "ana@correo.com", "Password123A", "11111111A", "1111222233334444"
        ));
        lista.aniadirExterno(crearExterno(
                "nick2", "Luis", "luis@correo.com", "Password123A", "22222222B", "5555666677778888"
        ));

        fw = new FileWriter(rutaFichero);
        lista.grabar(fw);
        fw.close();

        assertTrue(fichero.length() > 0);
    }

    @Test
    void cargar() throws Exception {
        ListaExterno lista = new ListaExterno(new CSVListaExternos());
        lista.aniadirExterno(crearExterno(
                "nick1", "Ana", "ana@correo.com", "Password123A", "11111111A", "1111222233334444"
        ));
        lista.aniadirExterno(crearExterno(
                "nick2", "Luis", "luis@correo.com", "Password123A", "22222222B", "5555666677778888"
        ));

        FileWriter fw = new FileWriter(rutaFichero);
        lista.grabar(fw);
        fw.close();

        ListaExterno listaCargada = new ListaExterno(new CSVListaExternos());
        FileReader fr = new FileReader(rutaFichero);
        listaCargada.cargar(fr);
        fr.close();

        assertEquals(2, listaCargada.getExternos().size());

        FileWriter fwVacio = new FileWriter(rutaFichero);
        fwVacio.close();

        ListaExterno listaVacia = new ListaExterno(new CSVListaExternos());
        FileReader frVacio = new FileReader(rutaFichero);
        listaVacia.cargar(frVacio);
        frVacio.close();

        assertEquals(0, listaVacia.getExternos().size());
    }

    @Test
    void listaExternos() throws Exception {
        ListaExterno lista = new ListaExterno(new CSVListaExternos());

        assertEquals("", lista.listaExternos());

        lista.aniadirExterno(crearExterno(
                "nick1", "Ana", "ana@correo.com", "Password123A", "11111111A", "1111222233334444"
        ));
        lista.aniadirExterno(crearExterno(
                "nick2", "Luis", "luis@correo.com", "Password123A", "22222222B", "5555666677778888"
        ));

        String resultado = lista.listaExternos();
        assertTrue(resultado.contains("ana@correo.com"));
        assertTrue(resultado.contains("luis@correo.com"));

        ponerExternosANull(lista);
        assertThrows(NullPointerException.class, lista::listaExternos);
    }

    @Test
    void getExterno() throws Exception {
        ListaExterno lista1 = new ListaExterno(new CSVListaExternos());
        assertThrows(IllegalArgumentException.class, () -> lista1.getExterno(null));

        ListaExterno lista2 = new ListaExterno(new CSVListaExternos());
        ponerExternosANull(lista2);
        assertThrows(IllegalStateException.class, () -> lista2.getExterno("ana@correo.com"));

        ListaExterno lista3 = new ListaExterno(new CSVListaExternos());
        IExterno ex = crearExterno(
                "nick1", "Ana", "ana@correo.com", "Password123A", "11111111A", "1111222233334444"
        );
        lista3.aniadirExterno(ex);

        IExterno resultado = lista3.getExterno("ana@correo.com");
        assertEquals(ex, resultado);

        assertThrows(IllegalArgumentException.class, () -> lista3.getExterno("otro@correo.com"));

        ListaExterno lista4 = new ListaExterno(new CSVListaExternos());
        assertThrows(IllegalArgumentException.class, () -> lista4.getExterno("ana@correo.com"));
    }
}