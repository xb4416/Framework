package testngAssignmnets;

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

public class assignmnetOne {
	WebDriver driver;
	WebDriverWait wait;
	
	@BeforeMethod
	  public void initTest() {
		driver = new ChromeDriver();
		String url= "https://demo.guru99.com/V4/";
		driver.get(url);
		driver.manage().window().maximize();
	  }	
	@Test
	  public void testElementPresence() {
		  WebElement loginButton = driver.findElement(By.cssSelector("input[type='submit']")); 
		  WebElement resetButton = driver.findElement(By.cssSelector("input[type='reset']")); 
		  boolean isLoginButtonPresent = checkElementPresence(loginButton);			
		  boolean isResetButtonPresent = checkElementPresence(resetButton);
		  boolean finalResult = isLoginButtonPresent && isResetButtonPresent;
		  Assert.assertTrue(finalResult, "Either Login or Reset button is missing!");	  
		
	  }
	@AfterMethod
	  public void afterMethod() {
		driver.quit();
	  }
	
	  boolean checkElementPresence(WebElement element){
		boolean status = true;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		try {
			wait.until(ExpectedConditions.visibilityOf(element));
			
		} catch (Exception e) {
			return false;
		}	
		return status;		
	}
		
}

