package testngtests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ValidateLoginUsingCreditnals {
	WebDriver driver;
	@BeforeMethod
	public void SetUp() {
		driver=new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
		
	}
	@Test
	public void loginWithValidCreditinals() {
		driver.findElement(By.id("username")).sendKeys("sayed1991");
		driver.findElement(By.id("password")).sendKeys("arks@1234");
		driver.findElement(By.id("login")).click();
		Assert.assertEquals(driver.getTitle(), "Adactin.com - Search Hotel");

		
	}
	@Test
	public void loginWithValidUsernameandInvalidPassword() {
		driver.findElement(By.id("username")).sendKeys("sayed1991");
		driver.findElement(By.id("password")).sendKeys("sdrnghh");
		driver.findElement(By.id("login")).click();
		Assert.assertEquals(driver.getTitle(), "Adactin.com - Hotel Reservation System");
		
		
	}
	@Test
	public void loginWithInvalidUserNameandValidPassword() {
		driver.findElement(By.id("username")).sendKeys("qwerty1234");
		driver.findElement(By.id("password")).sendKeys("arks@1234");
		driver.findElement(By.id("login")).click();
		Assert.assertEquals(driver.getTitle(), "Adactin.com - Hotel Reservation System");
		
	}
	@Test
	public void loginWithInvalidUserNameandInValidPassword() {
		driver.findElement(By.id("username")).sendKeys("qwerty1234");
		driver.findElement(By.id("password")).sendKeys("sdgfdhgdf");
		driver.findElement(By.id("login")).click();
		Assert.assertEquals(driver.getTitle(), "Adactin.com - Hotel Reservation System");
		
	}
	@Test
	public void loginWithvalidUserNameandEmptyPassword() {
		driver.findElement(By.id("username")).sendKeys("qwerty1234");
		driver.findElement(By.id("password")).sendKeys("");
		driver.findElement(By.id("login")).click();
		Assert.assertEquals(driver.getTitle(), "Adactin.com - Hotel Reservation System");
		
	}
	@Test
	public void loginWithEmptyUserNameandValidPassword() {
		driver.findElement(By.id("username")).sendKeys("");
		driver.findElement(By.id("password")).sendKeys("arks@1234");
		driver.findElement(By.id("login")).click();
		Assert.assertEquals(driver.getTitle(), "Adactin.com - Hotel Reservation System");
		
		
	}
	@Test
	public void loginWithEmptyUserNameandEmptyPassword() {
		driver.findElement(By.id("username")).sendKeys("");
		driver.findElement(By.id("password")).sendKeys("");
		driver.findElement(By.id("login")).click();
		Assert.assertEquals(driver.getTitle(), "Adactin.com - Hotel Reservation System");
		
	}
	@AfterMethod
	public void teardown() {
		driver.quit();
	}

}
