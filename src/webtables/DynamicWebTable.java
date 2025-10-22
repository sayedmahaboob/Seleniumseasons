package webtables;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicWebTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.timeanddate.com/worldclock/");
		driver.manage().window().maximize();
		WebElement block=driver.findElement(By.xpath("//table[@class=\"zebra fw tb-theme\"]/tbody"));
		List <WebElement> allRows=block.findElements(By.tagName("tr"));
		for(WebElement row:allRows) {
			List <WebElement>allColumns=row.findElements(By.tagName("td"));
			for(WebElement col:allColumns) {
				System.out.print(col.getText()+"\t");
			}
			System.out.println();
		}
		driver.quit();

	}
	

}
