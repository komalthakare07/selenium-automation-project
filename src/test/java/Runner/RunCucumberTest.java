package Runner;

import org.testng.annotations.Listeners;

import Listeners.TestListener;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

// TEST CLASS (runner): run this file to start all scenarios
@Listeners(TestListener.class)
@CucumberOptions(
        features = "src/test/resources",
        glue = {"Runner", "Hooks"},
        plugin = {"pretty", "html:target/cucumber-report.html"})
public class RunCucumberTest extends AbstractTestNGCucumberTests {
}