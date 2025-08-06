package Day2;
import BaseClass.baseClass;
import java.time.Duration;
import java.util.NoSuchElementException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class multipleElement {

	WebDriver driver;

	@BeforeMethod
	public void setUp() {

		this.driver = baseClass.setup("chrome");
	}

	@Test
	public void Test() {

		driver.get("https://demoqa.com/dynamic-properties");
		driver.manage().window().maximize();

		WebElement beforeColorchange = driver.findElement(By.id("colorChange"));
		System.out.println("Class name before color chage " + beforeColorchange.getAttribute("class"));

		FluentWait<WebDriver> wait = new FluentWait<>(driver).withTimeout(Duration.ofSeconds(10))
				.pollingEvery(Duration.ofSeconds(5)).ignoring(NoSuchElementException.class);

		WebElement buttonEnable = wait.until(ExpectedConditions.elementToBeClickable(By.id("enableAfter")));
		System.out.println(buttonEnable.getText());

		WebElement afterColorchange = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("colorChange")));
		System.out.println("Class name after color chage " + afterColorchange.getAttribute("class"));
		
		WebElement buttonVisible = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("visibleAfter")));
		System.out.println(buttonVisible.getText());
      
	}

}
