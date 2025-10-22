package checkboxes;

import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CheckBoxesDemo1 {
	WebDriver driver;
	@BeforeMethod
	public void setUP() {
		driver=new ChromeDriver();
		driver.get("https://echoecho.com/htmlforms09.htm");
		driver.manage().window().maximize();
		
	}
@Test
public void checkBox1() throws InterruptedException, IOException {
	Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Milk']")).isSelected());
	Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Butter']")).isSelected());
	Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Cheese']")).isSelected());
}
@Test
public void checkBox2() throws InterruptedException, IOException {
	List <WebElement>allElements=driver.findElements(By.xpath("//td[@class='table5']/child::input"));
	JavascriptExecutor js=(JavascriptExecutor)driver;
	WebElement element;
	for (int i=0;i<allElements.size();i++) {
		if(!allElements.get(i).isSelected()) {
			element=allElements.get(i);
			
			js.executeScript("arguments[0].click();", element);
			
		}
	}
	Thread.sleep(3000);
	Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Milk']")).isSelected());
	Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Butter']")).isSelected());
	Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Cheese']")).isSelected());
}
@Test
public void checkBox3() throws InterruptedException, IOException {
	List <WebElement>allElements=driver.findElements(By.xpath("//td[@class='table5']/child::input"));
	JavascriptExecutor js=(JavascriptExecutor)driver;
	WebElement element;
	for (int i=0;i<allElements.size();i++) {
		if(allElements.get(i).isSelected()) {
			element=allElements.get(i);
			
			js.executeScript("arguments[0].click();", element);
			
		}
	}
	Thread.sleep(3000);
	Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Milk']")).isSelected());
	Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Butter']")).isSelected());
	Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Cheese']")).isSelected());
}
	
	
	
	

	
	
	
	
	
	
	
	
	
	
	

@AfterMethod
public void tearDown() throws InterruptedException {
	Thread.sleep(3000);
	driver.quit();
	
}
}