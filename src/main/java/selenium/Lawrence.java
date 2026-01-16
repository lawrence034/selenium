package selenium;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Lawrence {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		WebDriver driver = new FirefoxDriver();
		System.setProperty("webdriver.gecko.driver",
				"C:\\Users\\iammk\\geckodriver\\Downloads\\geckodriver-v0.36.0-win-aarch64\\geckodriver.exe");
		driver.get("https://www.flipkart.com/");
		
		// Take screenshot
		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

		// Save screenshot
		FileUtils.copyFile(src, new File("./screenshots/google.png"));

//		driver.quit();
		driver.close();
		System.out.println("print message in console");
	}

}
