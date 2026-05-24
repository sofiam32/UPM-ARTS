package es.upm.fis2026.sistema;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BlackBoxSistemaTest {

    private Sistema sistema;

    @BeforeEach
    void setUp() {
        sistema = new Sistema();
    }

    @Test
    void testLoggingUsuarioValido() {
        sistema.altaExterno("nick,nombre,test@gmail.com,contrasenia123,12345678A,1234567812345678");
        boolean resultado = sistema.logging("test@gmail.com,contrasenia123");
        assertTrue(resultado);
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
    void testLoggingcCorreoNoRegistrado() {
        boolean resultado = sistema.logging("noexiste@gmail.com,contrasenia123");
        assertFalse(resultado);
    }

    @Test
    void testLoggingContraseniaIncorrecta() {
        sistema.altaExterno("nick,nombre,test@gmail.com,contrasenia123,12345678A,1234567812345678");
        boolean resultado = sistema.logging("test@gmail.com,contraseniaMAL");
        assertFalse(resultado);
    }
}