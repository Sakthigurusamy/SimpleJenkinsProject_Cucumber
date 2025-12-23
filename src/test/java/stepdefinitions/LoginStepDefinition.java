package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import utils.*;

public class LoginStepDefinition {

    WebDriver driver;
    LoginPage loginPage;

    @Given("application is up and running")
    public void application_is_up_and_running() throws InterruptedException {
        driver = DriverClass.getDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        loginPage = new LoginPage(driver);
        Thread.sleep(3000);
    }
    @When("user enters username and password")
    public void user_enters_username_and_password() {
        loginPage.enterUserName();
        loginPage.enterPassword();

    }
    @Then("homepage of the application should be displayed")
    public void homepage_of_the_application_should_be_displayed() {
        loginPage.clickOnSignIn();

    }

}
