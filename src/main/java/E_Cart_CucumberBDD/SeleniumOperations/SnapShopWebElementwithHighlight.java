package E_Cart_CucumberBDD.SeleniumOperations;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SnapShopWebElementwithHighlight {
	public static void main(String args[]) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.flipkart.com");
		driver.manage().window().maximize();
		
		WebElement flight = driver.findElement(By.cssSelector("a[aria-label='Flight Bookings']"));
		WebElement toy=driver.findElement(By.cssSelector("a[href*='/toys/action']"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].style.border='3 px solid red'", toy);
		
		String timestamp = new SimpleDateFormat("dd-MM-yyyy-HH-mm-ss").format(new Date());
		File src = toy.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src, new File(System.getProperty("user.dir")+"\\SnapShots\\"+"Toy_"+timestamp+".jpg"));
		flight.click();
		Thread.sleep(100);
		driver.navigate().back();
		driver.close();
	}
	
}
