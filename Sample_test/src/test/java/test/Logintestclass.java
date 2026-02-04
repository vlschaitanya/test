package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import page.*;


public class Logintestclass {
	static WebDriver driver;
	
	
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver;
		LoginPage loginpage;
		
		driver= new ChromeDriver();
		loginpage = new LoginPage(driver);
		
		loginpage.navigateTo();
		loginpage.login("standard_user", "secret_sauce");
		Thread.sleep(2000);
		
		loginpage.navigateTo();
		loginpage.login("invalid_user", "wrong_password");
		Thread.sleep(2000);
		
		driver.quit();
	}
	

}
