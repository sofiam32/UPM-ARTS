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

class WhiteBoxCSVListaExternosTest {

    private final String rutaFichero = "test_csv_lista_externos_wb.csv";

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
        FileWriter fw = new FileWriter(rutaFichero);
        csv.grabar(listaVacia, fw);
        fw.close();

        File fichero = new File(rutaFichero);
        assertTrue(fichero.exists());

        List<IExterno> listaUnElemento = new ArrayList<>();
        listaUnElemento.add(crearExternoValido("nick1", "Ana", "ana@correo.com", "11111111A", "1111222233334444"));

        fw = new FileWriter(rutaFichero);
        csv.grabar(listaUnElemento, fw);
        fw.close();

        assertTrue(fichero.length() > 0);

        List<IExterno> listaVarios = new ArrayList<>();
        listaVarios.add(crearExternoValido("nick1", "Ana", "ana@correo.com", "11111111A", "1111222233334444"));
        listaVarios.add(crearExternoValido("nick2", "Luis", "luis@correo.com", "22222222B", "5555666677778888"));

        fw = new FileWriter(rutaFichero);
        csv.grabar(listaVarios, fw);
        fw.close();

        assertThrows(Exception.class, () -> csv.grabar(null, null));
    }

    @Test
    void cargar() throws Exception {
        CSVListaExternos csv = new CSVListaExternos();

        FileWriter fw = new FileWriter(rutaFichero);
        fw.close();

        FileReader fr = new FileReader(rutaFichero);
        List<IExterno> listaVacia = csv.cargar(fr);
        fr.close();
        assertEquals(0, listaVacia.size());

        List<IExterno> listaUnaIteracion = new ArrayList<>();
        listaUnaIteracion.add(crearExternoValido("nick1", "Ana", "ana@correo.com", "11111111A", "1111222233334444"));

        fw = new FileWriter(rutaFichero);
        csv.grabar(listaUnaIteracion, fw);
        fw.close();

        fr = new FileReader(rutaFichero);
        List<IExterno> listaCargada1 = csv.cargar(fr);
        fr.close();
        assertEquals(1, listaCargada1.size());

        List<IExterno> listaVariasIteraciones = new ArrayList<>();
        listaVariasIteraciones.add(crearExternoValido("nick1", "Ana", "ana@correo.com", "11111111A", "1111222233334444"));
        listaVariasIteraciones.add(crearExternoValido("nick2", "Luis", "luis@correo.com", "22222222B", "5555666677778888"));

        fw = new FileWriter(rutaFichero);
        csv.grabar(listaVariasIteraciones, fw);
        fw.close();

        fr = new FileReader(rutaFichero);
        List<IExterno> listaCargada2 = csv.cargar(fr);
        fr.close();
        assertEquals(2, listaCargada2.size());

        assertThrows(Exception.class, () -> csv.cargar(null));
    }
}