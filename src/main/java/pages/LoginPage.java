package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    By txtEmail = By.id("email");
    By txtPassword = By.id("password");
    By submitButton = By.xpath("//button[@type='submit']");

    public LoginPage(WebDriver driver, int timeoutSeconds) {
        super(driver,timeoutSeconds);
    }

    public void loginAs(String email, String password){
        type(txtEmail,email);
        type(txtPassword,password);
        click(submitButton);
    }

}
