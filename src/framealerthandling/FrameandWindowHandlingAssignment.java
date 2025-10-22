package framealerthandling;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FrameandWindowHandlingAssignment {
	WebDriver driver;
	@BeforeMethod
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/V4/");
		driver.manage().window().maximize();
		
	}
	@Test
	public void alertHandling() throws InterruptedException  {
		driver.findElement(By.xpath("//input[@name='uid']")).sendKeys("mngr589366");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("yjahunA");
		driver.findElement(By.xpath("//input[@name='btnLogin']")).click();
		driver.findElement(By.xpath("//a[text()='Delete Account']")).click();
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@name='accountno']")).sendKeys("123456");
		driver.findElement(By.xpath("//input[@name='AccSubmit']")).click();
		driver.switchTo().alert().accept();
		Alert alert=driver.switchTo().alert();
		Assert.assertEquals(alert.getText(), "Account does not exist");
		alert.accept();
		
		
		
		
	}
		
	@AfterMethod
	public void teardown() throws InterruptedException {
		Thread.sleep(3000);
		driver.quit();
	}

}
