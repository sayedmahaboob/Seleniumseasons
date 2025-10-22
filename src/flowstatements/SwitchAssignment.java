package flowstatements;

import java.util.Scanner;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class SwitchAssignment {

	public static void main(String[] args) {
		System.out.println("Enter web drriver");
		Scanner input=new Scanner(System.in);
		String drive=input.next();
		WebDriver driver;
		switch (drive) {
		case "chrome": driver=new ChromeDriver();
		break;
		case "firefox": driver=new FirefoxDriver();	
		break;
		case "edge": driver= new EdgeDriver();
		break;
			

		default:
			break;
		}
		
		
		

	}

}
