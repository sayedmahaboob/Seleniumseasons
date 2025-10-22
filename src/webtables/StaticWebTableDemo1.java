package webtables;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class StaticWebTableDemo1 {
	WebDriver driver=new ChromeDriver();

	@BeforeMethod
	public void setUp() {
		// TODO Auto-generated method stub
		
		driver.get("https://www.timeanddate.com/worldclock/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3000));
		

}
	@Test
	public void webTables() {
		String part1="//table/tbody/tr[";
		String part2="]/td[1]";
		for (int i=1;i<=36;i++) {
			
			System.out.println(driver.findElement(By.xpath(part1+i+part2)).getText());
			
			
		}
		
	}
	

public void tearDown() {
	driver.quit();
	
}
}