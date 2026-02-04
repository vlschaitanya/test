package test;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import page.googlesearchpage;

public class Googlesearchtest_pom {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		Googlesearch();
		Thread.sleep(2000);
		driver.quit();
	}
	public static void Googlesearch() {
		driver = new ChromeDriver();
		driver.get("http://www.google.com");
		driver.manage().window().maximize();
		googlesearchpage.textbox_search(driver).sendKeys("India");
		googlesearchpage.textbox_search(driver).sendKeys(Keys.ENTER);
		
		
	}

}
