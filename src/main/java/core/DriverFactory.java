package core;

import config.ConfigManager;
import config.FrameworkConfig;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import java.time.Duration;

public final class DriverFactory {

    private DriverFactory() {} // Prevent instantiation

    public static WebDriver create() {
        FrameworkConfig cfg = ConfigManager.get();
        String browser = cfg.browser().toLowerCase();
        boolean headless = cfg.headless();

        WebDriver driver;
        switch (browser) {
            case "edge" -> {
                EdgeOptions eo = new EdgeOptions();
                if (headless) eo.addArguments("headless");
                driver = new EdgeDriver(eo);
            }
            case "chrome" -> {
                ChromeOptions co = new ChromeOptions();
                if (headless) co.addArguments("headless");
                driver = new ChromeDriver(co);
            }
            default -> throw new IllegalStateException("Unsupported browser: " + browser);
        }

        // Desactiva esperas implícitas: solo usaremos esperas explícitas
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        return driver;
    }
}
