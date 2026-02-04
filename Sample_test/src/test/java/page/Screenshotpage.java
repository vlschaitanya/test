package page;

import java.io.File;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class Screenshotpage {
	public static void main(String[] args) throws  {
		//WebDriver driver = new ChromeDriver();
		
		
		WebDriver driver1 = new ChromeDriver();
		driver1.get("http://www.google.com");
		
		File src = ((TakesScreenshot)driver1).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src, new File("E:\\screenshot:\\AppsScreenshot.png"));
		
		driver1.quit();

}
