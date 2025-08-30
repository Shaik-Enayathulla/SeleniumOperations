package E_Cart_CucumberBDD.SeleniumOperations;

import java.io.FileReader;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ValidatingLinksOnWebPage {

	public static void main(String[] args) throws IOException {
		
		WebDriver driver = new ChromeDriver();
		Properties p = new Properties();
		FileReader file = new FileReader(System.getProperty("user.dir")+"\\Links.properties");
		p.load(file);
		
		driver.get(p.getProperty("ApplicationURL"));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		List<WebElement> linksOrg = driver.findElements(By.tagName("a")); //Capture all the Link WebElements in a List
		List<WebElement> links = new ArrayList<>(linksOrg.subList(0, 10));
		int ValidLinks=0,BrokenLinks=0;
		for(WebElement link:links)  //Iterate each link
		{
			String hreftext = link.getAttribute("href");  //Get the href value of each link
			if(hreftext==null || hreftext.isEmpty())
			{
				continue;
			}
			else
			{
				try
				{
					URL linkurl = new URL(hreftext);  //converting each href into a ULR format to send to server
					
					HttpURLConnection HitURL = (HttpURLConnection) linkurl.openConnection();   //Establish the Server connection with the linkurl
					HitURL.connect(); //Connect or sent the link to the server
					
					if(HitURL.getResponseCode()>=400) //Validating the Response code of a server based on that we will know the broken link if status code >=400
					{
						System.out.println("Broken Link where the Status code is "+HitURL.getResponseCode());
						BrokenLinks++;
					}
					else
					{
						System.out.println("It a Valid/Working Link where the Status code is "+HitURL.getResponseCode());
						ValidLinks++;
					}
					HitURL.disconnect();
				}
				catch(Exception e)
				{
					System.out.println("Exception for link: "+e.getMessage());
				}
				
			}
		}
		System.out.println("Total broken links are "+BrokenLinks+" and Valid Links are "+ValidLinks);
		System.out.println("Overall link on a launched wepage is "+(BrokenLinks+ValidLinks));
		file.close();
		driver.close();
	}
}
