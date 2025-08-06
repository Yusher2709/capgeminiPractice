package BaseClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class baseClass {
	public static WebDriver driver;

	public static WebDriver setup(String browser) {
		if (browser.equalsIgnoreCase("edge")) {
			System.setProperty("webdriver.edge.driver", "./Zdrivers/msedgedriver.exe");
			driver = new EdgeDriver();
		} else {
			System.setProperty("webdriver.chrome.driver", "./Zdrivers/chromedriver.exe");
			driver = new ChromeDriver();
		}
		return driver;
	}

}
