package Day3;
import BaseClass.baseClass;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Alerts {
	WebDriver driver;

	@BeforeMethod
	public void setup() {

		this.driver = baseClass.setup("chrome");

	}

	@Test
	public void test() {
		driver.get("https://testautomationpractice.blogspot.com/#");
		driver.manage().window().maximize();
		
		driver.findElement(By.id("promptBtn")).click();
		
		Alert alert= driver.switchTo().alert();
		
		String str ="Yuvaraj";
		
		alert.sendKeys(str);
		alert.accept();
		
		String actualValue= driver.findElement(By.id("demo")).getText();
		String ExpectedValue = "Hello "+ str +"! How are you today?";
		
		if(actualValue.equalsIgnoreCase(ExpectedValue)) {
			
			System.out.println("Test passed "+ actualValue + " Displayed");
		}
		else {
			
			System.out.println("Test failed value mismatch");
		}
		
		
		
		
		
		
	}
	

}
