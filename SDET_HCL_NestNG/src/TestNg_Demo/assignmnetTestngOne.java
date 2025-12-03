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

public class assignmnetTestngOne {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void initTest() {
        // ✅ Set ChromeDriver path
//        System.setProperty("webdriver.chrome.driver", "C:\\drivers\\chromedriver.exe");

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.guru99.com/V4/");       
        System.out.println("Browser launched successfully!");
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

    boolean checkElementPresence(WebElement element) {
   	 wait = new WebDriverWait(driver, Duration.ofSeconds(10));
       try {
           wait.until(ExpectedConditions.visibilityOf(element));
           return true;
       } catch (Exception e) {
           return false;
       }
   }

    @AfterMethod
    public void cleanUpTest() {
        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed successfully.");
        }
    }
}
