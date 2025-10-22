package waits;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ExplicitWaitDemo1 {
	WebDriver driver;
	@BeforeMethod
	public void setUP() {
		driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
@Test
public void implicitWait() throws InterruptedException, IOException {
	driver.findElement(By.xpath("//p[text()='Forgot your password? '] ")).click();
	driver.findElement(By.xpath("//input[@class='oxd-input oxd-input--active']")).sendKeys("mahaboob");
	
	
	
	
	
}
@AfterMethod
public void tearDown() throws InterruptedException {
	Thread.sleep(3000);
	driver.quit();
	
	
}
}
