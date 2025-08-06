package Day4;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import BaseClass.baseClass;

public class ParallelExecution {
	
	WebDriver driver;
	
	@BeforeMethod
	@Parameters("browser")
	public void setup(String browser) {
	    if (browser.equalsIgnoreCase("chrome")) {
	        this.driver=baseClass.setup(browser);
	        System.out.println("Chrome Execution Started");
	    } else if (browser.equalsIgnoreCase("edge")) {
	    	 this.driver=baseClass.setup(browser);
	    	 System.out.println("Edge Execution Started");
	    }
	}

	
	@Test
	public void Test() {
		

		try {
			driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

			driver.findElement(By.name("username")).sendKeys("Admin");
			driver.findElement(By.name("password")).sendKeys("admin123");

			driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			
			String expectedText="dashboard";
			String actualText = driver.findElement(By.xpath("//div[contains(@class, 'header-title')]//h6")).getText();
			SoftAssert softAssert = new SoftAssert();
			softAssert.assertTrue(actualText.equalsIgnoreCase(expectedText), "Strings do not match (ignoring case)");

//			if (headerText.equalsIgnoreCase("dashboard")) {
//				System.out.println("Login Test Passed. Header text: " + headerText);
//			} else {
//				System.out.println("Login test failed. Header found: " + headerText);
//			}

		} catch (Exception e) {
			System.out.println("Exception occurred during login: " + e.getMessage());
			
		}
		
	}
	
	@AfterMethod
	public void TearDown() {
		
		driver.quit();
	}

}
