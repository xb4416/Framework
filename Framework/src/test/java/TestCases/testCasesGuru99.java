package TestCases;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import PageObjects.loginPageGuru99;
import PageObjects.managerHomePageGuru99;
import Utility.utility;

public class testCasesGuru99 {
	RemoteWebDriver driver;
	Properties prop;
	loginPageGuru99 loginPage;
	managerHomePageGuru99 managerHomePage;
	
	public void loadConfig() throws IOException {
		try {
			prop = new Properties();
			FileInputStream configFile = new FileInputStream("src\\test\\java\\Resources\\config.properties");
			prop.load(configFile);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	@BeforeMethod
	public void setup() throws IOException {
		loadConfig();
		  String url=prop.getProperty("url");
		  String browser=prop.getProperty("browser");
		  if(browser.equalsIgnoreCase("chrome")) {
			  driver= new ChromeDriver();
			  System.out.println("launch chrome browser");
			  	  }else if(browser.equalsIgnoreCase("edge")) {
			  		  driver= new EdgeDriver();
			  		  System.out.println("launch edge browser");
			  	  }
			  	  else {
			  		  System.out.println("no browser is defined");
			  	  }
		  driver.get(url);
		  driver.manage().window().maximize();		
		  loginPage = new loginPageGuru99(driver);
	}
	
	@AfterMethod
	public void teardown() {
		  driver.quit();
	}
	
	@Test (description = "TC 1 – Validate of guru99 webpage page of title")
	public void TestCase1_ValidatePageTitle() {
		Assert.assertTrue(loginPage.checkTitle());
	}
	
	@Test (description = "TC 2 – Validate presence of UserId, Password, Login and Reset buttons")
	public void TestCase2_ValidateElementPresence() {
		Assert.assertTrue(loginPage.isUserNamePresent());
		Assert.assertTrue(loginPage.isPasswordPresent());
		Assert.assertTrue(loginPage.isLoginButtonPresent());
		Assert.assertTrue(loginPage.isResetButtonPresent());
	}
	
	@Test (description = "TC 3 – Validate user is able to login with valid credentials")
	public void TestCase3_ValidateLoginFunctionality() throws IOException {
		String[] creditials = utility.checkLogin("Sheet1");
		loginPage.enterUserName(creditials[0]);
		loginPage.enterPassword(creditials[1]);
		loginPage.clickLoginButton();
		managerHomePage = new managerHomePageGuru99(driver);
		Assert.assertTrue(managerHomePage.validateManagerPageTitle());
		
	}
	@Test (description = "TC 4 – Validate the page title after successful login")
	public void TestCase4_ValidatePageTitleAfterLogin() throws IOException {
		String[] creditials = utility.checkLogin("Sheet1");
		loginPage.enterUserName(creditials[0]);
		loginPage.enterPassword(creditials[1]);
		loginPage.clickLoginButton();
		managerHomePage = new managerHomePageGuru99(driver);
		Assert.assertTrue(managerHomePage.validateManagerPageTitle());
	}
	
	@Test (description = "TC 5 – Validate presence of Manager and New Customer links on Manager Home Page")
	public void TestCase5_ValidateElementPresenceOnManagerHomePage() throws IOException {
		String[] creditials = utility.checkLogin("Sheet1");
		loginPage.enterUserName(creditials[0]);
		loginPage.enterPassword(creditials[1]);
		loginPage.clickLoginButton();
		managerHomePage = new managerHomePageGuru99(driver);
		Assert.assertTrue(managerHomePage.isManagerLinkPresent());
		Assert.assertTrue(managerHomePage.isNewCustomerLinkPresent());
	}
	

}
