package radiobuttons;

import java.io.IOException;
import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RadioButtonDemo1 {
	WebDriver driver;
	@BeforeMethod
	public void setUP() {
		driver=new ChromeDriver();
		driver.get("https://echoecho.com/htmlforms10.htm#google_vignette");
		driver.manage().window().maximize();
		
	}
@Test
public void radioButton1() throws InterruptedException, IOException {
	Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Milk']")).isSelected());
	Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Butter']")).isSelected());
	Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Cheese']")).isSelected());
}
@Test
public void radioButton2() throws InterruptedException, IOException {
	driver.findElement(By.xpath("//input[@value='Cheese']")).click();
	Thread.sleep(3000);
	Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Milk']")).isSelected());
	Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Butter']")).isSelected());
	Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Cheese']")).isSelected());
}
	
	
	

	
	
	
	
	
	
	
	
	
	
	

@AfterMethod
public void tearDown() throws InterruptedException {
	Thread.sleep(3000);
	driver.quit();
	
}
}