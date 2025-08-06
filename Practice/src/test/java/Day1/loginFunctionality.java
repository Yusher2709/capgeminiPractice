package Day1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


import io.github.bonigarcia.wdm.WebDriverManager;

public class loginFunctionality {

	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		try {
			driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

			driver.findElement(By.name("username")).sendKeys("Admin");
			driver.findElement(By.name("password")).sendKeys("admin123");

			driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			
			String headerText = driver.findElement(By.xpath("//div[contains(@class, 'header-title')]//h6")).getText();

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
