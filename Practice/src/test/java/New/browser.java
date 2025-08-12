package New;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import BaseClass.baseClass;

public class browser {
WebDriver driver;
	
	@BeforeMethod
	public void setup() {

		this.driver = baseClass.setup("chrome");

	}
	
	@Test
	public void test() throws IOException {
		
		driver.get("https://testng.org/");
		
		 String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());

		
		TakesScreenshot screenshot=(TakesScreenshot)driver;
		

		
		File scrFile = screenshot.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(scrFile, new File("./Screenshots/image"+timestamp+".png"));
		
		WebElement element = driver.findElement(By.xpath("//h2[@id='_welcome_to_testng']"));
		File scrFile1 = element.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(scrFile1, new File("./Screenshots/image1"+timestamp+".png"));
		
	}


}
