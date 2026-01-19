package selenium;

import base.TestBase;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;

public class DummyTest extends TestBase {

	@Test
	public void takeScreenshotTest() throws IOException {

		driver.get("https://www.flipkart.com");

		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

		FileUtils.copyFile(src, new File("./screenshots/flipkart.png"));
	}
}
