package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;

public class WelcomePage {

    private final AndroidDriver driver;

    public WelcomePage(AndroidDriver driver) {
        this.driver = driver;
    }

    private WebElement textoBienvenida() {
        return driver.findElement(AppiumBy.accessibilityId("tvBienvenida"));
    }

    private WebElement botonCerrarSesion() {
        return driver.findElement(AppiumBy.accessibilityId("btnCerrarSesion"));
    }

    private WebElement modalTituloCerrarSesion() {
        return driver.findElement(AppiumBy.accessibilityId("modalTituloCerrarSesion"));
    }

    private WebElement modalMensajeCerrarSesion() {
        return driver.findElement(AppiumBy.accessibilityId("modalMensajeCerrarSesion"));
    }

    private WebElement botonConfirmarCerrarSesion() {
        return driver.findElement(AppiumBy.accessibilityId("btnConfirmarCerrarSesion"));
    }

    private WebElement botonCancelarCerrarSesion() {
        return driver.findElement(AppiumBy.accessibilityId("btnCancelarCerrarSesion"));
    }

    public boolean estaVisibleBienvenida() {
        return textoBienvenida().isDisplayed();
    }

    public String obtenerTextoBienvenida() {
        return textoBienvenida().getText();
    }

    public void cerrarSesion() {
        botonCerrarSesion().click();
    }

    public boolean estaVisibleModalCerrarSesion() {
        return modalTituloCerrarSesion().isDisplayed() && modalMensajeCerrarSesion().isDisplayed();
    }

    public String obtenerTextoModalCerrarSesion() {
        return modalMensajeCerrarSesion().getText();
    }

    public void confirmarCerrarSesion() {
        botonConfirmarCerrarSesion().click();
    }

    public void cancelarCerrarSesion() {
        botonCancelarCerrarSesion().click();
    }
}
