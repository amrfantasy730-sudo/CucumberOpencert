package runnerPackage;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/main/resources/Features",
        glue = "StepDefinitions",
        plugin = {
                "pretty",
                "html:target/htmlReport",
                "json:target/cucumber-report.json"
        }

)
public class Runner extends AbstractTestNGCucumberTests {
}