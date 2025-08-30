package E_Cart_CucumberBDD.SeleniumOperations;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;
import junit.framework.Assert;

public class AutoSuggestGoogleSearch {

	public static void main(String[] args) throws AWTException, InterruptedException {
		//WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new EdgeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		Wait<WebDriver> wait =  new FluentWait<>(driver)
				.withTimeout(Duration.ofSeconds(10))
				.pollingEvery(Duration.ofSeconds(2))
				.ignoring(NoSuchElementException.class);
		
		driver.get("https://www.google.com");
		WebElement search_box = driver.findElement(By.cssSelector("textarea#APjFqb"));
		search_box.sendKeys("publicis sapient");
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		Thread.sleep(30000);
		
		
		
		/*List<WebElement> dropDownValues = driver.findElements(By.xpath("//li[contains(@class,'sbct')]//span"));
		
		
		for(WebElement value:dropDownValues)
		{
			System.out.println(value.getText());
			if(value.getText().equalsIgnoreCase("publicis sapient"))
			{
				value.click();
				Assert.assertTrue(true);
			}
			else
			{
				System.out.println("Please enter the corect search text");
			}
		}*/
		driver.close();

	}

}
