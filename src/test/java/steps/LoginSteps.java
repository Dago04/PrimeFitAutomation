package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.HomePage;
import pages.LoginPage;
import support.TestContext;

public class LoginSteps {

    private final TestContext context;
    private LoginPage login;
    private HomePage home;

    public LoginSteps(TestContext context) {
        this.context = context;
    }

    @Given("I am on the login page")
    public void I_am_on_the_login_page() {
        login = new LoginPage(context.getDriver(), context.getConfig().timeoutSeconds());
        login.openUrl(context.getConfig().baseUrl());
    }

    @When("I enter the email {string} and the password {string}")
    public void I_enter_the_email_and_the_password(String email, String password) {
        login.loginAs(email, password);
        home = new HomePage(context.getDriver(), context.getConfig().timeoutSeconds());
    }

    @Then("I should see the home page")
    public void I_should_see_the_home_page() throws InterruptedException {
        Assert.assertTrue(home.isLoaded(), "Home page is not loaded");
        Thread.sleep(5000);
    }
}
