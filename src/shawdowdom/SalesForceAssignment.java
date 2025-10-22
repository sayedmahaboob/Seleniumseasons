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

public class SalesForceAssignment {
	WebDriver driver;
	@BeforeMethod
	public void setup() {
		driver=new ChromeDriver();
		driver.get("http://watir.com/examples/shadow_dom.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
	}
	@Test
	public void shadowDom() throws InterruptedException, AWTException {
		WebElement shadowHost=driver.findElement(By.xpath("//div[@id='shadow_host']"));
		SearchContext shadowRoot=shadowHost.getShadowRoot();
		shadowRoot.findElement(By.cssSelector("input[type='text']")).sendKeys("selenium");
		Thread.sleep(3000);
		
		
		
		
		
		
	}
	@AfterMethod
	public void tearDown() throws InterruptedException {
		Thread.sleep(3000);
		driver.quit();
	}

}
