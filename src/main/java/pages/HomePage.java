package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage{
    private final By panel = By.cssSelector("h1");

    public HomePage(WebDriver driver, int timeoutSeconds) {
        super(driver, timeoutSeconds);
    }

    public boolean isLoaded(){
        return isDisplayed(panel);
    }
}
