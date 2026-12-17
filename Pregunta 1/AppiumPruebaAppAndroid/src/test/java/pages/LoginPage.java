package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class LoginPage {

    private final AndroidDriver driver;

    public LoginPage(AndroidDriver driver) {
        this.driver = driver;
    }

    private List<WebElement> inputs() {
        return driver.findElements(By.className("android.widget.EditText"));
    }

    private WebElement inputUsuario() {
        return inputs().get(0);
    }

    private WebElement inputPassword() {
        return inputs().get(1);
    }

    private WebElement botonLogin() {
        return driver.findElement(AppiumBy.accessibilityId("btnLogin"));
    }

    private WebElement tituloLogin() {
        return driver.findElement(AppiumBy.accessibilityId("tvTituloLogin"));
    }

    private WebElement modalTituloError() {
        return driver.findElement(AppiumBy.accessibilityId("modalTituloError"));
    }

    private WebElement modalMensajeError() {
        return driver.findElement(AppiumBy.accessibilityId("modalMensajeError"));
    }

    private WebElement botonAceptarModal() {
        return driver.findElement(AppiumBy.accessibilityId("btnAceptarModal"));
    }

    public boolean estaVisiblePantallaLogin() {
        return tituloLogin().isDisplayed();
    }

    public void escribirUsuario(String usuario) {
        WebElement campo = inputUsuario();
        campo.click();
        campo.clear();
        campo.sendKeys(usuario);
    }

    public void escribirPassword(String password) {
        WebElement campo = inputPassword();
        campo.click();
        campo.clear();
        campo.sendKeys(password);

        try {
            driver.hideKeyboard();
        } catch (Exception ignored) {
        }
    }

    public void tapLogin() {
        botonLogin().click();
    }

    public void login(String usuario, String password) {
        escribirUsuario(usuario);
        escribirPassword(password);
        tapLogin();
    }

    public boolean estaVisibleModalError() {
        return modalTituloError().isDisplayed() && modalMensajeError().isDisplayed();
    }

    public String obtenerTextoModalError() {
        return modalMensajeError().getText();
    }

    public void cerrarModalError() {
        botonAceptarModal().click();
    }
}
