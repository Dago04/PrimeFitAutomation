package pages;

import core.Waits;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BasePage {

    protected final WebDriver driver;
    protected final Waits waits;

    protected BasePage(WebDriver driver, int timeoutSeconds) {
        this.driver = driver;
        this.waits = new Waits(driver, timeoutSeconds);
    }

    public void openUrl(String url) {
        driver.get(url);
    }

    protected void click(By locator) {
        WebElement element = waits.clickable(locator);
        waits.scrollIntoViewCenter(element);
        element.click();
    }

    protected void type(By locator, String text){
        WebElement element = waits.visible(locator);
        waits.scrollIntoViewCenter(element);
        element.clear();
        element.sendKeys(text);
    }

    protected String text(By locator){
        return waits.visible(locator).getText();
    }

    protected boolean isDisplayed(By locator){
        try {
            return waits.visible(locator).isDisplayed();
        } catch (Exception e){
            return false;
        }
    }

}
