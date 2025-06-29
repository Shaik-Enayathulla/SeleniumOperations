package E_Cart_CucumberBDD.SeleniumOperations;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.devtools.*;
import org.openqa.selenium.edge.EdgeDriver;


public class CaturingScreenShot {

	public static void main(String[] args) throws IOException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().deleteAllCookies();
		driver.get("http://www.flipkart.com");
		driver.manage().window().maximize();
		
		/*File directory = new File(System.getProperty("user.dir") + "\\SnapShots");
	      if (!directory.exists()) 
	      {
	        directory.mkdir();
	      }*/
		
		//TakesScreenshot snap = (TakesScreenshot) driver;
		String timestamp = new SimpleDateFormat("yyyy-mm-dd-HH-mm-ss").format(new Date());
		String name = "Snap_"+timestamp+".jpeg";
		File shot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(shot, new File(".\\SnapShots\\"+name));
		driver.close();
	}

}
