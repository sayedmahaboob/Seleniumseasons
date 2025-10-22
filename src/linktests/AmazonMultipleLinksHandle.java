package linktests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonMultipleLinksHandle {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/?tag=msndeskstdin-21&ref=pd_sl_3nvnap9gn3_e&adgrpid=1319415610409622&hvadid=82463739609610&hvnetw=o&hvqmt=e&hvbmt=be&hvdev=c&hvlocint=&hvlocphy=149231&hvtargid=kwd-82464407407007:loc-90&hydadcr=5622_2377266&msclkid=1c6c975630001c679b8ff04db9c601e7");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		WebElement block=driver.findElement(By.xpath("//*[@id=\"navFooter\"]/div[1]/div/div[5]"));
		List <WebElement> allElements=block.findElements(By.tagName("a"));
		for(int i=0;i<allElements.size();i++) {
			WebElement item=allElements.get(i);
			System.out.println(item.getAttribute("href"));
			System.out.println(item.getText());
			item.click(); 
			
			driver.getCurrentUrl();
			driver.getTitle();
			driver.navigate().back();
		 block=driver.findElement(By.xpath("//*[@id=\"navFooter\"]/div[1]/div/div[5]"));
			 allElements=block.findElements(By.tagName("a"));
			
			
			
		}
		driver.quit();
		

	}

}
