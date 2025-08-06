package Day3;

import BaseClass.baseClass;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class NestedFrame {
	WebDriver driver;

	@BeforeMethod
	public void setup() {

		this.driver = baseClass.setup("edge");

	}

	@Test
	public void test() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

		driver.get("https://www.dezlearn.com/nested-iframes-example/");
		driver.manage().window().maximize();

		driver.switchTo().frame("parent_iframe");
		WebElement frame=driver.findElement(By.tagName("h4"));
		System.out.println(frame.getText());
		driver.findElement(By.xpath("//*[normalize-space(text()) = 'Click Here']")).click();

		System.out.println(wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("processing"))).getText());

		driver.switchTo().frame("demo_frame1");
		WebElement frame2=driver.findElement(By.tagName("h4"));
		System.out.println(frame2.getText());
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", frame2);

		driver.findElement(By.xpath("//*[normalize-space(text()) = 'Click Here']")).click();
		System.out.println(wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("processing"))).getText());

		driver.switchTo().defaultContent();
		System.out.println(wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h2"))).getText());

	}

}
