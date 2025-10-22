package framealerthandling;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FrameHandlingDemo2 {
	WebDriver driver;
	@BeforeMethod
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.angelfire.com/super/badwebs/");
		driver.manage().window().maximize();
		
	}
	@Test
	public void frameHandling() {
		driver.switchTo().frame("main");
		driver.findElement(By.xpath("//a[contains(@href,'monkeyspaw')]")).click();
		driver.switchTo().defaultContent();
		driver.switchTo().frame("contents");
		driver.findElement(By.xpath("//a[contains(@href,'users.ipa')]")).click();
		
		
	}
	@AfterMethod
	public void teardown() throws InterruptedException {
		Thread.sleep(3000);
		driver.quit();
	}

}
