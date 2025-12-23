package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/resources/stories/Login.feature",glue = {"stepdefinitions","hooks"},plugin = "pretty")
public class TestRunnerClass extends AbstractTestNGCucumberTests {


}
