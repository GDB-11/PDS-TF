package steps;

import base.BaseTest;
import pages.LoginPage;
import pages.SecurePage;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginSteps extends BaseTest {

    private LoginPage loginPage;
    private SecurePage securePage;
    @Given("que el usuario abre el navegador")
    public void abrirNavegador() {
        iniciarNavegador();
        loginPage = new LoginPage(driver);
        securePage = new SecurePage(driver);
    }
    @Given("ingresa a la pagina de login")
    public void ingresarPagina() {
        loginPage.ingresarPagina();
    }
    @When("ingresa el usuario {string}")
    public void ingresarUsuario(String usuario) {
        loginPage.ingresarUsuario(usuario);
    }
    @When("ingresa la password {string}")
    public void ingresarPassword(String clave) {
        loginPage.ingresarPassword(clave);
    }
    @When("hace clic en Login")
    public void hacerLogin() {
        loginPage.hacerLogin();
    }
    @Then("se muestra el mensaje de inicio de sesion exitoso")
    public void validarLogin() {
        assertTrue(securePage.obtenerMensaje()
                .contains("You logged into a secure area!"));
    }
    @When("hace clic en Logout")
    public void hacerLogout() {
        securePage.hacerLogout();
    }
    @Then("retorna a la pagina de login")
    public void validarLogout() {
        assertTrue(loginPage.validarLoginPage());
    }
    @After
    public void finalizar() {
        cerrarNavegador();
    }
}