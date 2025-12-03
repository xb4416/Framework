package testngAssignmnets;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;

public class assignmnetTwo {
	
	WebDriver driver;
	WebDriverWait wait;
  @Test(dataProvider = "loginData")  
  public void f(String userId, String password, String expectedResult) {
	  driver.get("http://demo.guru99.com/V4/");
	  

	  WebElement userField = driver.findElement(By.name("uid"));
	  userField.sendKeys(userId);
	  WebElement passwordField = driver.findElement(By.name("password"));
	  passwordField.sendKeys(password);
	  WebElement loginButton = driver.findElement(By.name("btnLogin"));
	  loginButton.click();
	  
	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	  boolean loginSucceeded  = false;
	  try {
	        wait.until(ExpectedConditions.titleIs("Guru99 Bank Manager HomePage"));
	         loginSucceeded = true;   // Valid login success
	    }
	    catch (Exception e) {
	        //Title not found → Check if alert is present (invalid login)
	        if (isAlertPresent()) {
	            loginSucceeded = false;
	            driver.switchTo().alert().accept();
	        }
	    }

	    // ASSERTIONS
	    if (expectedResult.equals("Pass")) {
	        Assert.assertTrue(loginSucceeded, "Expected PASS but FAILED for user: " + userId);
	    } else {
	        Assert.assertFalse(loginSucceeded, "Expected FAIL but PASSED for user: " + userId);
	    }
	  }
  
  
  @BeforeMethod
  public void setup() {
	  driver= new ChromeDriver();
	  driver.manage().window().maximize();
	  
  }

  @AfterMethod
  public void tearDown() {
	  driver.quit();
  }

  @DataProvider
  public Object[][] loginData() {
    return new Object[][] {
      new Object[] {"mngr646389", "azYzAjU", "Pass"},
      new Object[] {"mngr646390", "jYsUtAb", "Pass"},
      new Object[] {"HCLTech", "Testing", "Fail"},
    };
  }
  
  public boolean isAlertPresent() {
	    try {
	        driver.switchTo().alert();
	        return true;
	    } catch (NoAlertPresentException e) {
	        return false;
	    }
	}

}
