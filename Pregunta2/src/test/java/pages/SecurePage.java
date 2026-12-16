package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SecurePage {

    private WebDriver driver;

    private By mensaje = By.id("flash");
    private By btnLogout = By.cssSelector("a[href='/logout']");

    public SecurePage(WebDriver driver) {
        this.driver = driver;
    }
    public String obtenerMensaje() {
        return driver.findElement(mensaje).getText();
    }
    public void hacerLogout() {
        driver.findElement(btnLogout).click();
    }
}