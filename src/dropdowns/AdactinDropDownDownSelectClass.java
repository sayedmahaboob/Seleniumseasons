package dropdowns;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class AdactinDropDownDownSelectClass {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
		driver.findElement(By.id("username")).sendKeys("sayed1991");
		driver.findElement(By.id("password")).sendKeys("Arks@1234");
		driver.findElement(By.id("login")).click();
		Thread.sleep(3000);
		WebElement drop=driver.findElement(By.id("location"));
		Select course=new Select(drop);
		List <WebElement>allOptions	=course.getOptions();
		for(WebElement option:allOptions) {
			System.out.println(option.getText());
		}
		WebElement drop1=driver.findElement(By.id("hotels"));
		Select course1=new Select(drop1);
		List <WebElement>allOptions1	=course1.getOptions();
		for(WebElement temp:allOptions1) {
			System.out.println(temp.getText());
		}
		WebElement drop2=driver.findElement(By.id("room_type"));
		Select course2=new Select(drop2);
		List <WebElement>allOptions2	=course2.getOptions();
		for(WebElement temp:allOptions2) {
			System.out.println(temp.getText());
		}
		
		
		
		
		driver.quit();
		
		
		
		

	}

}
