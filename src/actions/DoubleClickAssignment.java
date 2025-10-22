package actions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DoubleClickAssignment {
	WebDriver driver;
	@BeforeMethod
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.pepperfry.com/");
		driver.manage().window().maximize();
		
	}
	@Test
	public void javaScriptClick() throws InterruptedException {
		
		List <WebElement>elements=driver.findElements(By.xpath("//p[text()='Partner With Us']/parent::div/descendant::div"));
		WebElement element=null;
		
	JavascriptExecutor js	=((JavascriptExecutor)driver);
	for(int i=0;i<elements.size();i++) {
		element=elements.get(i);
		js.executeScript("arguments[0].click();", element);
		Thread.sleep(3000);
	}

		
		
		
		
		
		
		
		
	}
	@AfterMethod
	public void teardown() throws InterruptedException {
		Thread.sleep(3000);
		driver.quit();
	}

}
