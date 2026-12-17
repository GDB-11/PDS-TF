package base;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import java.net.URL;
import java.time.Duration;

public class BaseTest {

    protected AndroidDriver driver;

    @BeforeEach
    public void setUp() throws Exception {
        UiAutomator2Options options = new UiAutomator2Options();

        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName("Samsung");

        //comando para encontrar el uid es: adb devices
        options.setUdid("R5CWB2350PY");

        // Cambia esta ruta por la de tu APK real
        options.setApp("/Users/elvermaytahernandez/Desktop/Sprint Boot/ClasePruebasUnitarias/Ultima clase pruebas unitarias/AplicaciondeBienvenida/app/build/outputs/apk/debug/app-debug.apk");

        // Usa tu package y activity reales
        options.setAppPackage("com.example.aplicaciondebienvenida");
        options.setAppActivity("com.example.aplicaciondebienvenida.MainActivity");

        options.setCapability("appium:allowTestPackages", true);

        options.setAdbExecTimeout(Duration.ofSeconds(120));
        options.setUiautomator2ServerInstallTimeout(Duration.ofSeconds(120));

        driver = new AndroidDriver(
                new URL("http://127.0.0.1:4723/"),
                options
        );

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
