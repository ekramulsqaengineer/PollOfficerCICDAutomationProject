package Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Base {
	public static WebDriver driver;
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe"); 
		 WebDriver driver  = new ChromeDriver();
		 //web driver setup end/
		  
		 //get url//
		   driver.get("https://bag-votting.zhbsolutions.com/");
		   driver.manage().window().maximize();
		   //get url end//

	}

}
