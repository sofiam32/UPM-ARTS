package es.upm.fis2026.persistencia;

import es.upm.fis2026.negocio.model.Externo;
import es.upm.fis2026.negocio.model.IExterno;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BlackBoxCSVListaExternosTest {

    private final String rutaFichero = "test_csv_lista_externos_bb.csv";

    @BeforeEach
    void limpiarFichero() {
        File f = new File(rutaFichero);
        if (f.exists()) {
            f.delete();
        }
    }

    private IExterno crearExternoValido(
            String nick,
            String nombre,
            String correo,
            String dni,
            String tarjeta) {
        return new Externo(nick, nombre, correo, "Password123A", dni, tarjeta);
    }

    @Test
    void grabar() throws Exception {
        CSVListaExternos csv = new CSVListaExternos();

        List<IExterno> listaVacia = new ArrayList<>();
        FileWriter fw1 = new FileWriter(rutaFichero);
        assertDoesNotThrow(() -> csv.grabar(listaVacia, fw1));
        fw1.close();

        List<IExterno> listaConElementos = new ArrayList<>();
        listaConElementos.add(crearExternoValido("nick1", "Ana", "ana@correo.com", "11111111A", "1111222233334444"));
        listaConElementos.add(crearExternoValido("nick2", "Luis", "luis@correo.com", "22222222B", "5555666677778888"));

        FileWriter fw2 = new FileWriter(rutaFichero);
        assertDoesNotThrow(() -> csv.grabar(listaConElementos, fw2));
        fw2.close();

        File fichero = new File(rutaFichero);
        assertTrue(fichero.exists());
        assertTrue(fichero.length() > 0);
    }

    @Test
    void cargar() throws Exception {
        CSVListaExternos csv = new CSVListaExternos();

        FileWriter fw = new FileWriter(rutaFichero);
        fw.close();

        FileReader fr = new FileReader(rutaFichero);
        List<IExterno> listaVacia = csv.cargar(fr);
        fr.close();

        assertNotNull(listaVacia);
        assertEquals(0, listaVacia.size());

        List<IExterno> listaOriginal = new ArrayList<>();
        listaOriginal.add(crearExternoValido("nick1", "Ana", "ana@correo.com", "11111111A", "1111222233334444"));
        listaOriginal.add(crearExternoValido("nick2", "Luis", "luis@correo.com", "22222222B", "5555666677778888"));

        fw = new FileWriter(rutaFichero);
        csv.grabar(listaOriginal, fw);
        fw.close();

        fr = new FileReader(rutaFichero);
        List<IExterno> listaCargada = csv.cargar(fr);
        fr.close();

        assertEquals(2, listaCargada.size());
    }
}