package runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "F://Selenium-BDD//src//test//java//Features",
        tags = "@Login",
        glue = {"stepDefinitions"},
        plugin = {
                "pretty",
                "html:F://Selenium-BDD//test-output//cucumber-report.html",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}

)
public class TestRunner {
}
