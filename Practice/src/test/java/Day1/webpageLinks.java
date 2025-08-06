package Day1;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class webpageLinks {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/links");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement container = driver.findElement(By.xpath("//*[@id='linkWrapper']"));
	
		
		List<WebElement> links =  container.findElements(By.tagName("a"));
		
		System.out.println("Total links found: " + links.size());
		
		/*for(WebElement link : links) {
			
			System.out.println(link + " " + link.getText());
			System.out.println(link.getAttribute("href"));
			
		}*/
	}

}
