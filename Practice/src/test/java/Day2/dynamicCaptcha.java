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

public class dynamicCaptcha {

	WebDriver driver;

	@BeforeMethod
	public void setUp() {
		this.driver = baseClass.setup("chrome"); 
	}

	@Test
	public void captchaTest() {

		driver.get("https://2captcha.com/demo/geetest");
		driver.manage().window().maximize();

		FluentWait<WebDriver> wait = new FluentWait<>(driver).withTimeout(Duration.ofSeconds(20))
				.pollingEvery(Duration.ofSeconds(5)).ignoring(NoSuchElementException.class);

		WebElement captchaclick = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.className("geetest_radar_tip_content")));
		System.out.println("CAPTCHA Clicked: " + captchaclick.getText());

		captchaclick.click();

		wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.cssSelector("div.geetest_holder.geetest_mobile.geetest_ant.geetest_embed")));
		System.out.println("CAPTCHA Displayed");

	}
}
