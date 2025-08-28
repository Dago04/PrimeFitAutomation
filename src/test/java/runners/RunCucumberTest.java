package runners;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = { "steps", "hooks" },
        plugin = {
                "pretty",
                "html:target/cucumber-report.html",
                "json:target/cucumber/cucumber.json",
                "junit:target/cucumber/cucumber.xml"
        },
        monochrome = true,
        tags = "not @wip"
)
public class RunCucumberTest extends AbstractTestNGCucumberTests { }