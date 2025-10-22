package actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DragandDropAssignmentEmi {
	WebDriver driver;
	@BeforeMethod
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://emicalculator.net/#google_vignette");
		driver.manage().window().maximize();
		
	}
	@Test
	public void dragandDrop() {
	
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//div[@id='loanamountslider']/child::span"))).dragAndDropBy(driver.findElement(By.xpath("//div[@id='loanamountslider']/child::span")), 80, 0)
		.build().perform();
		action.moveToElement(driver.findElement(By.xpath("//div[@id='loaninterestslider']/child::span"))).dragAndDropBy(driver.findElement(By.xpath("//div[@id='loaninterestslider']/child::span")), 150, 0)
		.build().perform();
		action.moveToElement(driver.findElement(By.xpath("//div[@id='loantermslider']/ child::span"))).dragAndDropBy(driver.findElement(By.xpath("//div[@id='loantermslider']/ child::span")), -110, 0)
		.build().perform();
		
	}
	@AfterMethod
	public void teardown() throws InterruptedException {
		Thread.sleep(6000);
		driver.quit();
	}

}
