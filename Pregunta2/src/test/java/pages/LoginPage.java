package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;

    private By username = By.id("username");
    private By password = By.id("password");
    private By btnLogin = By.cssSelector("button[type='submit']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }
    public void ingresarPagina() {
        driver.get("https://the-internet.herokuapp.com/login");
    }
    public void ingresarUsuario(String usuario) {
        driver.findElement(username).sendKeys(usuario);
    }
    public void ingresarPassword(String clave) {
        driver.findElement(password).sendKeys(clave);
    }
    public void hacerLogin() {
        driver.findElement(btnLogin).click();
    }
    public boolean validarLoginPage() {
        return driver.findElement(btnLogin).isDisplayed();
    }
}