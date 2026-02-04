package maven_bdd;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Googlesearch {
		WebDriver driver;
		
		//step1: open the browser
		@Given("browser is open")
		public void givenBrowserIsOpen( ) {
			driver = new ChromeDriver();
			driver.manage().window().maximize();
		}
		
	
		//step2: naviagate to google serach page
		@Given("user is on google search page")
		public void givenUserIsOnGoogleSearchPage() {
			driver.navigate().to("https://www.google.com");
		}
		
		//step3: Enter text in the search box and press Enter
		@When("user enters a text in search box")
		public void whenUserEntersTextInSearchBox() {
			driver.findElement(By.name("q")).sendKeys("India");
			driver.findElement(By.name("q")).sendKeys(Keys.ENTER);
		}
			
		//step4: verify user is on the search result page
		@Then("user is navigated to search result")
			public void thenUserIsNavigatedTosearchpageresults() throws InterruptedException {
			Thread.sleep(2000);
			driver.quit(); //close the browser
		
	}

}
