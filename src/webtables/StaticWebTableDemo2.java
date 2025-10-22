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

public class StaticWebTableDemo2 {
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
		WebElement  table=driver.findElement(By.xpath("//table[@class='zebra fw tb-theme']/tbody"));
		List <WebElement> allRows	=table.findElements(By.tagName("tr"));
		for(WebElement row:allRows) {
			List <WebElement> allColumns=row.findElements(By.tagName("td"));
			for(WebElement col:allColumns) {
				System.out.print(col.getText()+"\t");
			}
			System.out.println();
		}
		
	}
	
@AfterMethod
public void tearDown() {
	driver.quit();
	
}
}