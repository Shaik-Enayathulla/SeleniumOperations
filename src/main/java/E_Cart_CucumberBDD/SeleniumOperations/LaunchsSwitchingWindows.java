package E_Cart_CucumberBDD.SeleniumOperations;

import java.time.Duration;
import java.util.ArrayList;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class LaunchsSwitchingWindows {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("http://www.xerox.com");
		//Actions act = new Actions(driver);
		//act.keyDown(Keys.CONTROL).sendKeys(Keys.TAB).keyUp(Keys.CONTROL).perform();
		driver.switchTo().newWindow(WindowType.TAB);
		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tabs.get(1));
		driver.get("http://www.amazon.com");
		driver.switchTo().window(tabs.get(0));
		driver.navigate().to("http://flipkart.com");
	}

}
