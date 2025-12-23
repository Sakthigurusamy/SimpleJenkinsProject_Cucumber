package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver){ //Constructor
        this.driver= driver;
    }

    //Locators

    private By userName = By.xpath("//input[@name = 'username']");
    private By password = By.xpath("//input[@name = 'password']");
    private By signInButton = By.xpath("//button[@type= 'submit']");

    public void enterUserName(){
        driver.findElement(userName).sendKeys("Admin");
    }

    public void enterPassword(){
        driver.findElement(password).sendKeys("admin123");
    }

    public void clickOnSignIn(){
        driver.findElement(signInButton).click();

    }

}
