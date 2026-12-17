package test;

import base.BaseTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pages.LoginPage;
import pages.WelcomePage;

public class LoginTest extends BaseTest {

    @Test
    public void loginExitoso_debeMostrarBienvenida() {
        LoginPage loginPage = new LoginPage(driver);
        WelcomePage welcomePage = new WelcomePage(driver);

        loginPage.login("admin", "123456");

        Assertions.assertTrue(welcomePage.estaVisibleBienvenida());
        Assertions.assertTrue(
                welcomePage.obtenerTextoBienvenida().contains("Bienvenido, admin")
        );
    }

    @Test
    public void loginIncorrecto_debeMostrarModalError() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("otro", "000000");

        Assertions.assertTrue(loginPage.estaVisibleModalError());
        Assertions.assertTrue(
                loginPage.obtenerTextoModalError().contains("Usuario o contraseña incorrecto")
        );
    }

    @Test
    public void cerrarSesion_debeVolverAlLogin() {
        LoginPage loginPage = new LoginPage(driver);
        WelcomePage welcomePage = new WelcomePage(driver);

        loginPage.login("admin", "123456");
        Assertions.assertTrue(welcomePage.estaVisibleBienvenida());

        welcomePage.cerrarSesion();

        Assertions.assertTrue(welcomePage.estaVisibleModalCerrarSesion());
        welcomePage.confirmarCerrarSesion();

        Assertions.assertTrue(loginPage.estaVisiblePantallaLogin());
    }

    @Test
    public void cerrarSesion_alCancelarDebePermanecerEnBienvenida() {
        LoginPage loginPage = new LoginPage(driver);
        WelcomePage welcomePage = new WelcomePage(driver);

        loginPage.login("admin", "123456");
        Assertions.assertTrue(welcomePage.estaVisibleBienvenida());

        welcomePage.cerrarSesion();

        Assertions.assertTrue(welcomePage.estaVisibleModalCerrarSesion());
        welcomePage.cancelarCerrarSesion();

        Assertions.assertTrue(welcomePage.estaVisibleBienvenida());
        Assertions.assertTrue(
                welcomePage.obtenerTextoBienvenida().contains("Bienvenido, admin")
        );
    }
}
