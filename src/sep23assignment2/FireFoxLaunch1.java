package sep23assignment2;

import org.openqa.selenium.firefox.FirefoxDriver;

public class FireFoxLaunch1 {

	public static void main(String[] args) {
		System.setProperty("webdriver.gecko.driver", "D:\\FLM\\FLM15th JULY\\geckodriver-v0.32.2-win32\\geckodriver.exe");
		new FirefoxDriver();
		

	}

}
