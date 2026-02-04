package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginpageFactory {
	private WebDriver driver;
	private final String url = "https://saucedemo.com/";
	
	//webelements using @FindBy
	@FindBy(id = "user-name")
	private WebElement usernameField;
	
	@FindBy(id = "password")
	private WebElement passwordField;
	
	@FindBy(id = "login-button")
	private WebElement loginButton;
	
	@FindBy(css = "h3[data-test='error']")
	private WebElement errorMessage;
	
	//constructor
	
	public LoginpageFactory(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	

	//Navigate to loginpage
	public void navigateTo() {
		if(!driver.getCurrentUrl().equals(url)) {
			driver.get(url);
			
		}
	}
	
	//perform login action
	public void login(String username, String password) {
		usernameField.sendKeys(username);
		passwordField.sendKeys(password);
		loginButton.click();
		
	}
	
	//get error message (for invalid login)
	public String getErrorMessage() {
		return errorMessage.getText();			
		}
	
	
	
	
	
	
	
	

}
