package selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Lawrence {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new FirefoxDriver();
		System.setProperty("webdriver.gecko.driver",
				"C:\\Users\\iammk\\geckodriver\\Downloads\\geckodriver-v0.36.0-win-aarch64\\geckodriver.exe");
		driver.get("https://www.flipkart.com/");
	
		driver.close();
		System.out.println("print message in console");
	}

}
