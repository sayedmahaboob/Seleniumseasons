package webtables;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DynamicWebTableDemo2 {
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
		String part2="]/td[";
		String part3="]";
		for (int i=1;i<=36;i++) {
			
			for(int j=1;j<=8;j++) {
				System.out.print(driver.findElement(By.xpath(part1+i+part2+j+part3)).getText()+"\t");
				
			}
			System.out.println();
			
			
			
		}
		
		
	}
	
@AfterMethod
public void tearDown() {
	driver.quit();
	
}
}