package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	 WebDriver driver;

	    // Locators
	    By username = By.id("username");

	    By password = By.id("password");

	    By loginBtn = By.id("submit");

	    // Constructor
	    public LoginPage(WebDriver driver) {

	        this.driver = driver;
	    }

	    // Action Methods
	    public void login(String user, String pass) {

	        driver.findElement(username).sendKeys(user);

	        driver.findElement(password).sendKeys(pass);

	        driver.findElement(loginBtn).click();
	    }


}
