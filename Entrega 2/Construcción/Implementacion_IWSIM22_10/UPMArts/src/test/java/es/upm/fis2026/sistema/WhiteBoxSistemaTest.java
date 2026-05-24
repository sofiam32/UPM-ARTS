package es.upm.fis2026.sistema;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class WhiteBoxSistemaTest {

    private Sistema sistema;

    @BeforeEach
    void setUp() {
        sistema = new Sistema();
    }

    @Test
    void testLoggingParametrosNull() {
        boolean resultado = sistema.logging(null);
        assertFalse(resultado);
    }

    @Test
    void testLoggingParametrosVacio() {
        boolean resultado = sistema.logging("");
        assertFalse(resultado);
    }

    @Test
    void testLoggingFormatoIncorrecto() {
        boolean resultado = sistema.logging("solocorreo");
        assertFalse(resultado);
    }

    @Test
    void testLoggingUsuarioValidoContraseniaCorrecta() {
        sistema.altaExterno("nick,nombre,test@gmail.com,contrasenia123,12345678A,1234567812345678");
        boolean resultado = sistema.logging("test@gmail.com,contrasenia123");
        assertTrue(resultado);
    }

    @Test
    void testLoggingUsuarioValidoContraseniaIncorrecta() {
        sistema.altaExterno("nick,nombre,test@gmail.com,contrasenia123,12345678A,1234567812345678");
        boolean resultado = sistema.logging("test@gmail.com,contraseniaMAL");
        assertFalse(resultado);
    }
}