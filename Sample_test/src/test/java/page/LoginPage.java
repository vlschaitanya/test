package page;

import org.openqa.selenium.*;

public class LoginPage {
	private WebDriver driver;
	private final String url = "https://saucedemo.com/";
	
	//locators
	private By usernameField = By.id("user-name");
	private By passwordField = By.id("password");
	private By loginButton = By.id("login-button");
	private By errorMessage = By.cssSelector("h3[data-test='error']");
	
	//constructor
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}
	
	//Navigate to loginpage
	public void navigateTo() {
		if(!driver.getCurrentUrl().equals(url)) {
			driver.get(url);
			
		}
	}
	
	//perform login action
	public void login(String username, String password) {
		driver.findElement(usernameField).sendKeys(username);
		driver.findElement(passwordField).sendKeys(password);
		driver.findElement(loginButton).click();
		
	}
	
	//get error message (for invalid login)
	public String getErrorMessage() {
		return driver.findElement(errorMessage).getText();			
		}
	

}
