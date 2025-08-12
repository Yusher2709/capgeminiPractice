package New;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import BaseClass.baseClass;

public class Testbrowser {
	
	WebDriver driver;
	
	@BeforeMethod
	public void setup() {

		this.driver = baseClass.setup("chrome");

	}
	
	@Test
	public void test() {
		
		driver.get("https://testng.org/");
		driver.switchTo().newWindow(WindowType.TAB);
		
	}


}
