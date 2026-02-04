package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Newtabpage {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://google.com");
		driver.manage().window().maximize();
		String intialHandle = driver.getWindowHandle();
	
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.saucedemo.com");
		
		String NewHandle = driver.getWindowHandle();
		
		//ensure there two windows open(main window+ new window)
		System.out.println(driver.getWindowHandles().size());
		//switch back to original window (main window+ new window)
		driver.switchTo().window(intialHandle);
		Thread.sleep(2000);
			
		//close thye main window and new window
		driver.close();
		System.out.println(driver);
		driver.quit();
		
	}

}
