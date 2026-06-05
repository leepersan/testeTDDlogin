import org.junit.Test;

import static org.testng.AssertJUnit.assertFalse;
import static org.testng.AssertJUnit.assertTrue;

public class SistemaLoginTest {


    @Test
    public void devePermitirLoginValido() {
        SistemaLogin login = new SistemaLogin();
        boolean resultado = login.autenticar("admin", "1234");
        assertTrue(resultado);
    }

    @Test
    public void deveRecusarSenhaInvalida() {
        SistemaLogin login = new SistemaLogin();
        boolean resultado = login.autenticar("admin", "12345");
        assertFalse(resultado);

    }

    @Test

    public void deveRecusarUtilizadorInvalido() {
        SistemaLogin login = new SistemaLogin();
        boolean resultado = login.autenticar("secretaria", "1234");
        assertFalse(resultado);
    }

    @Test
    public void deveRecusarUtilizadorNulo() {
        SistemaLogin login = new SistemaLogin();
        boolean resultado = login.autenticar(null, "1234");
        assertFalse(resultado);
    }

    @Test
    public void deveRecusarSenhaNula() {
        SistemaLogin login = new SistemaLogin();
        boolean resultado = login.autenticar("admin", null);
        assertFalse(resultado);
    }
}

