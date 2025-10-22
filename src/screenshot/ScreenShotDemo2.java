package screenshot;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ScreenShotDemo2 {
	WebDriver driver;
	@BeforeMethod
	public void setUP() {
		driver=new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
	}
@Test
public void scrollingDown() throws InterruptedException, IOException {
	TakesScreenshot ts=(TakesScreenshot)driver;
	File srcFile=ts.getScreenshotAs(OutputType.FILE);
	String path=System.getProperty("user.dir");
	FileUtils.copyFile(srcFile, new File(path+"\\adactin1.png"));
	
	
	
	
	
}
@AfterMethod
public void tearDown() throws InterruptedException {
	Thread.sleep(3000);
	driver.quit();
	
	
}
}
