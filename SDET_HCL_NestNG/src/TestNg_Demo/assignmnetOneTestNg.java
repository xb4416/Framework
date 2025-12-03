package TestNg_Demo;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class assignmnetOneTestNg {
	WebDriver driver;
	WebDriverWait wait;
	
	@BeforeMethod
	public void initTest(){
	// Creating the Chrome driver instance 
		//System.setProperty("webdriver.chrome.driver","C:\\Users\\GOOD\\Selenium\\chrome\\chromedriver.exe");
		driver = new ChromeDriver();
		String url= "https://demo.guru99.com/V4/";		
		driver.get(url);
		driver.manage().window().maximize();			
	}
	
	 @Test
	 public void testElementPresence(){
          /*
          * Call the below method - checkElementPresence 2 time
          * for LOGIN and RESET button
          * Store the result in 2 boolean variable
          * Do a logical AND for both the result
          * Assert the final result
          */
		  WebElement loginButton = driver.findElement(By.cssSelector("input[type='submit']")); 
		  WebElement resetButton = driver.findElement(By.cssSelector("input[type='reset']")); 
//		  boolean isLoginButtonPresent = checkElementPresence(By.xpath("//input[@name='btnLogin']"));
//		  boolean isResetButtonPresent = checkElementPresence(By.xpath("//input[@name='btnReset']"));
//		  System.out.println(loginButton.getText());
//		  System.out.println(resetButton.getText());
		  boolean isLoginButtonPresent = checkElementPresence(loginButton);
		  boolean isResetButtonPresent = checkElementPresence(resetButton);
		  boolean finalResult = isLoginButtonPresent && isResetButtonPresent;
		  Assert.assertTrue(finalResult, "Either Login or Reset button is missing!");	  

	  }
	  boolean checkElementPresence(WebElement element){
          // Use explicit wait to check if the element is visible or no.
          // If visible -> return true else return false
		  wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		  try {
	            wait.until(ExpectedConditions.visibilityOf(element));
	            return true;
	        } catch (Exception e) {
	            return false;
	        }
	  }
	  
	  @AfterMethod
	  public void cleanUpTest(){
	      // Clean up the driver instance - close the window
		  driver.quit();
	  }
}
