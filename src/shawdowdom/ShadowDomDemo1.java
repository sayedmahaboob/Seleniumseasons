package shawdowdom;

import java.awt.AWTException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ShadowDomDemo1 {
	WebDriver driver;
	@BeforeMethod
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://www.salesforce.com/in/?ir=1");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
	}
	@Test
	public void shadowDom() throws InterruptedException, AWTException {
		WebElement shadowHost1=driver.findElement(By.xpath("//div[@class='globalnav-wrapper-c360 ']"));
		SearchContext shawdowRoot1=shadowHost1.getShadowRoot();
		WebElement shadowHost2=shawdowRoot1.findElement( By.cssSelector("li.utility-icons-items login"));
		SearchContext shawdowRoot2=shadowHost2.getShadowRoot();
		shawdowRoot2.findElement(By.cssSelector("button.hgf-button"));

		
	
		
		
		
		
		
		
		
		
	}
	@AfterMethod
	public void tearDown() throws InterruptedException {
		Thread.sleep(3000);
		driver.quit();
	}

}
