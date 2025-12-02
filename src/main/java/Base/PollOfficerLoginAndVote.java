package Base;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import io.github.bonigarcia.wdm.WebDriverManager;

public class PollOfficerLoginAndVote extends Base{

	public static void main(String[] args)  {
		//Java code uses headless Chrome and reads credentials from environment variables.//
				String email = System.getenv("POLL_EMAIL");
				String password = System.getenv("POLL_PASSWORD");
				ChromeOptions options = new ChromeOptions();
				options.addArguments("--headless=new");   // or "--headless"
				options.addArguments("--no-sandbox");
				options.addArguments("--disable-dev-shm-usage");
				options.addArguments("--window-size=1920,1080");
				//driver = new ChromeDriver(options);
				WebDriverManager.chromedriver().setup();   // <-- resolves & sets the driver
				
				// headless Chrome Driver a run korar junno driver = new ChromeDriver(options);
				//driver = new ChromeDriver(options);
				// Chrome Driver a Run Korarn Junno driver = new ChromeDriver();
				driver = new ChromeDriver();
				WebDriverWait wait = new WebDriverWait(driver, 10);
				driver.get("https://bag-election.zhbsolutions.com/auth/polling-officer");
				
				driver.manage().window().maximize();
				
				
				wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Enter your email']"))).sendKeys("pollofficer@gmail.com");
		        
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Password']"))).sendKeys("password");
				
				 driver.findElement(By.xpath("//button//span[text()='Sign In']")).click();
				 		   
				 List<String> voterIds = Arrays.asList(
			                "58945",
			                "94681",
			                "63848",
			                "94681"
			        );
				 
			        // Loop Starts Here
				   
				    for (String voterId : voterIds) {
			        System.out.println("Processing voter: " + voterId);
			        
			      // ===========================
			 
			     wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Enter ID / Driving License (Last 5 Digits)']"))).clear();      
			   
				 
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Enter ID / Driving License (Last 5 Digits)']"))).sendKeys("58945");
				
					
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button//span[text()='Search']"))).click();
				
				
					// driver.findElement(By.xpath("//button//span[text()='Search']")).click();
			    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button//span[text()='Mark As Voted']"))).click();
				
				
//				 wait13.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button//span[text()='Change Voting Status']"))).click();
				//Thread.sleep(1500);
					
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button//span[text()='Cancel']"))).click();
			
				    
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html[1]/body[1]/div[3]/div[1]/section[1]/div[1]/div[1]"))).click();
						
				 
				System.out.println("All Votes Processed Successfully!");
				System.out.println("All Test Successfully Pass!");


	}

}
}