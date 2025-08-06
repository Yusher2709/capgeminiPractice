package Day2;
import BaseClass.baseClass;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class loginFunctionality {

	WebDriver driver;

	@BeforeMethod
	public void setUp() {

		this.driver = baseClass.setup("chrome");
	}

	@Test
	public void loginTest() {

		try {
			driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			driver.manage().window().maximize();
			
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			

			WebElement Username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
			WebElement Password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")));
			Username.sendKeys("Admin");
			Password.sendKeys("admin123");
			
			
			driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
			
			WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class, 'header-title')]//h6")));

			String headerText = element.getText();

			if (headerText.equalsIgnoreCase("dashboard")) {
				System.out.println("Login successful. Header text: " + headerText);
			} else {
				System.out.println("Login failed. Header found: " + headerText);
			}

		} catch (Exception e) {
			System.out.println("Exception occurred during login: " + e.getMessage());

		}
	}

}
