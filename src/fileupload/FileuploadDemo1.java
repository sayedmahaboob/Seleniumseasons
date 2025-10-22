package fileupload;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FileuploadDemo1 {
	WebDriver driver;
	@BeforeMethod
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://imgur.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
	}
	@Test
	public void fileupload() throws InterruptedException, AWTException {
		driver.findElement(By.xpath("//span[text()='New post']/preceding-sibling::img")).click();
		driver.findElement(By.xpath("//label[text()='Choose Photo/Video']/img")).click();
		Thread.sleep(3000);
		String filepath="D:\\FLM\\Assignment Screenshots\\carimage.jpeg";
		StringSelection file1=new StringSelection(filepath);
		Toolkit toolkit=Toolkit.getDefaultToolkit();
		Clipboard clipboard=toolkit.getSystemClipboard();
		clipboard.setContents(file1,null);
		Robot select=new Robot();
		select.keyPress(KeyEvent.VK_CONTROL);
		select.keyPress(KeyEvent.VK_V);
		select.keyRelease(KeyEvent.VK_V);
		select.keyRelease(KeyEvent.VK_CONTROL);
		select.keyPress(KeyEvent.VK_ENTER);
		select.keyRelease(KeyEvent.VK_ENTER);
		
		
		
		
		
		
	}
	@AfterMethod
	public void tearDown() throws InterruptedException {
		Thread.sleep(3000);
		driver.quit();
	}

}
