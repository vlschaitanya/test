package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class LanguageSteps {

    WebDriver driver;

    @Given("User launches Times of India website")
    public void user_launches_times_of_india_website() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://timesofindia.indiatimes.com/defaultinterstitial.cms?b=/");
    }

    @When("User selects Hindi language from language dropdown")
    public void user_selects_hindi_language_from_language_dropdown() {

        // Relative XPath
        WebElement hindi = driver.findElement(
                By.xpath("//a[contains(text(),'Hindi')]")
        );

        hindi.click();
    }

    @Then("Hindi language page should be displayed")
    public void hindi_language_page_should_be_displayed() {

        System.out.println("Page Title: " + driver.getTitle());
        driver.quit();
    }
}

