package dropdowns;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AdactinDropDownDemo1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
		driver.findElement(By.id("username")).sendKeys("sayed1991");
		driver.findElement(By.id("password")).sendKeys("Arks@1234");
		driver.findElement(By.id("login")).click();
		Thread.sleep(3000);
		WebElement drop=driver.findElement(By.xpath("//*[@id=\"search_form\"]/table/tbody/tr[2]"));
		List <WebElement> allItems=drop.findElements(By.tagName("option"));
		for(WebElement item:allItems) {
			System.out.println(item.getText());
		}
		WebElement drop2=driver.findElement(By.xpath("//*[@id=\"search_form\"]/table/tbody/tr[3]"));
		List <WebElement>allItems2=drop2.findElements(By.tagName("option"));
		for(WebElement item:allItems2) {
			System.out.println(item.getText());
		}
		WebElement drop3=driver.findElement(By.xpath("//*[@id=\"search_form\"]/table/tbody/tr[4]"));
		List <WebElement>allItems3=drop3.findElements(By.tagName("option"));
		for(WebElement item:allItems3) {
			System.out.println(item.getText());
		}
		driver.quit();
		
		
		
		

	}

}
