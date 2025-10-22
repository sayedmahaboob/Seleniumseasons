package javascriptexecutors;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ClickonElementsUsingJsExecutor {
	WebDriver driver;
	
	@BeforeMethod
	public void setUP() {
		driver=new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void windowHandle() throws InterruptedException {
		String homeId=driver.getWindowHandle();
	driver.findElement(By.xpath("//img[contains(@src,'google-play')]")).click();
	Set <String> windowIds=driver.getWindowHandles();
	Iterator <String> it=windowIds.iterator();
	while(it.hasNext()) {
		driver.switchTo().window(it.next());
		if(driver.getTitle().equals("Not found")) {
			break;
		}
	}
	driver.findElement(By.xpath("//input[@name='q']")).sendKeys("selenium");
	driver.findElement(By.xpath("//input[@value='Search']")).click();
	Thread.sleep(3000);
	driver.switchTo().window(homeId);
	Thread.sleep(3000);
	driver.findElement(By.xpath("//img[@src='img/ios-button.png']")).click();
	
	 windowIds=driver.getWindowHandles();
	 it=windowIds.iterator();
	while(it.hasNext()) {
		driver.switchTo().window(it.next());
		if(driver.getTitle().equals("TestFlight - Apple")) {
			break;
		}
	}
	driver.findElement(By.xpath("//a[text()='Terms of Service']")).click();
	Thread.sleep(3000);
	windowIds=driver.getWindowHandles();
	 it=windowIds.iterator();
	while(it.hasNext()) {
		driver.switchTo().window(it.next());
		if(driver.getTitle().equals("Legal - Apple Media Services - Apple")) {
			break;
		}
	}
	driver.findElement(By.xpath("//a[contains(@class,'banner-content')]")).click();
	Thread.sleep(3000);
	
	
	
		
		
		
	}
	@AfterMethod
	public void teardown() {
		driver.quit();
		
	}

}
