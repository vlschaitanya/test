package maven_bdd;

	import io.cucumber.java.en.Given;
	import io.cucumber.java.en.When;
	import io.cucumber.java.en.Then;

    import org.openqa.selenium.By;
    import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import static org.junit.Assert.assertTrue;
	
	
	
	public class tags_runner {
		WebDriver driver;

	    @Given("browser is open")
	    public void browser_is_open() {
	        driver = new ChromeDriver();
	    }

	    @Given("user is on login feature")
	    public void user_is_on_login_feature() {
	        driver.get("http://opensource-demo.orange.com/login");
	    }

	    @When("user enters {string} and {string}")
	    public void user_enters_username_and_password(String username, String password) {
	        driver.findElement(By.id("username")).sendKeys(username);
	        driver.findElement(By.id("password")).sendKeys(password);
	    }

	    @When("user clicks on login")
	    public void user_clicks_on_login() {
	        driver.findElement(By.id("loginButton")).click();
	    }

	    @Then("user is navigated to home page")
	    public void user_is_navigated_to_home_page() {
	        assertTrue(driver.getCurrentUrl().contains("home"));
	        driver.quit();
	}

}
