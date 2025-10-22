package linktests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Meesho {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.meesho.com/?srsltid=AfmBOopGXOE47kYVLGC1PPIvhqR7If2dSpUKpa884E0GPf1qSYPN6SM3");
		driver.manage().window().maximize();
		WebElement block=driver.findElement(By.xpath("//*[@id=\"__next\"]/div[4]/div[2]/div/div/div[2]/div[2]/div[24]/div[11]"));
		List <WebElement>productList	=block.findElements(By.tagName("span"));
		System.out.println(productList.size());
		for(int i=0;i<productList.size();i++) {
			WebElement item=productList.get(i);
			item.click();
			driver.navigate().back();
			Thread.sleep(2000);
			block=driver.findElement(By.xpath("//*[@id=\"__next\"]/div[4]/div[2]/div/div/div[2]/div[2]/div[24]/div[11]"));
			productList	=block.findElements(By.tagName("span"));
			
			
			
		}
		driver.quit();
		
		

	}

}
