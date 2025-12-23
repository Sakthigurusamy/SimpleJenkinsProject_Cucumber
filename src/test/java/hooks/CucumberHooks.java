package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import utils.DriverClass;

public class CucumberHooks {

    WebDriver driver;
    @Before

    public void setUpDriver(){
        DriverClass.getDriver();
    }

    @After

    public void tearDown(){
        DriverClass.quitDriver();
    }
}
