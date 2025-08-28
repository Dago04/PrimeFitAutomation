package hooks;


import config.ConfigManager;
import core.DriverFactory;
import support.TestContext;
import io.cucumber.java.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Hooks {

    private final TestContext context;

    public Hooks(TestContext context){
        this.context = context;
    }

    @Before(order = 0)
    public void start(Scenario scenario) {

        System.out.println("Starting :" + ConfigManager.get().baseUrl());
        WebDriver driver = DriverFactory.create();
        context.setDriver(driver);
        context.setConfig(ConfigManager.get());
    }

    @After(order = 0)
    public void stop(Scenario scenario){
        try{
            if(scenario.isFailed() && context.getDriver() instanceof TakesScreenshot ts){
                byte[] png = ts.getScreenshotAs(OutputType.BYTES);
                scenario.attach(png, "image/png", "failure-screenshot");
            }
        }finally{
            if(context.getDriver() != null){
                context.getDriver().quit();
            }
        }
    }

}
