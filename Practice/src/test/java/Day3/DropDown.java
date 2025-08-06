package Day3;
import BaseClass.baseClass;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class DropDown {
	WebDriver driver;

	@BeforeMethod
	public void setup() {

		this.driver = baseClass.setup("chrome");

	}

	@Test
	public void test() {
		driver.get("https://demoqa.com/menu#");
		driver.manage().window().maximize();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement menu = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(), 'Main Item 2')]")));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", menu);

		Actions action = new Actions(driver);
		wait.until(ExpectedConditions.elementToBeClickable(menu));

		action.moveToElement(menu).perform();

		WebElement submenu = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(), 'SUB SUB LIST')]")));

		action.moveToElement(submenu).perform();

		List<WebElement> items = driver.findElements(By.xpath("//*[@id=\"nav\"]/li[2]/ul/li[3]/ul/li"));

		for (WebElement item : items) {
			System.out.println(item.getText());
		}

	}

	@AfterMethod
	public void TearDown() {

		driver.quit();
	}

}
