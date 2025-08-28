package support;

import config.FrameworkConfig;
import org.openqa.selenium.WebDriver;

public class TestContext {
    private WebDriver driver;
    private FrameworkConfig config;

    public WebDriver getDriver() { return driver; }
    public void setDriver(WebDriver driver) { this.driver = driver; }

    public FrameworkConfig getConfig() { return config; }
    public void setConfig(FrameworkConfig config) { this.config = config; }
}