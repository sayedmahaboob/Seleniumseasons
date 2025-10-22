package switchdemo;

import java.util.Scanner;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchDemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input=new Scanner(System.in);
		String browser=input.next();
		WebDriver driver;
		switch (browser) {
		case "chrome":new ChromeDriver();
			
			break;

		default:
			break;
		}
	}

}
