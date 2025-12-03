package apache_poi;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.BeforeClass;

public class assignmnetOne {
	WebDriver driver;
	Properties prop;
  @BeforeClass
  public void loadConfig() throws IOException {
	  prop=new Properties();
	  FileInputStream configFile = new FileInputStream("src\\resources\\config.properties");
	  prop.load(configFile);
  }

  @BeforeMethod
  public void srtup() {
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
	  
  }

  @AfterMethod
  public void teardown() {
	  driver.quit();
  }

  @Test(dataProvider = "loginData")
  public void getLoginData(String username, String password) {
	  driver.findElement(By.name("uid")).sendKeys(username);
	  driver.findElement(By.name("password")).sendKeys(password);
	  driver.findElement(By.name("btnLogin")).click();
	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	  try {
	        wait.until(ExpectedConditions.titleIs("Guru99 Bank Manager HomePage"));
	        System.out.println("login successful with username :"+username+" and password :"+password);
	    }
	    catch (Exception e) {
	        //Title not found → Check if alert is present (invalid login)
	        if (isAlertPresent()) {
	            driver.switchTo().alert().accept();
	            System.out.println("login failed with username :"+username+" and password :"+password);
	        }
	    }
	  
  }
  
  @DataProvider
  public Object[][] loginData() throws EncryptedDocumentException, IOException {
	  
	  FileInputStream excelFile = new FileInputStream("src\\resources\\TestData.xlsx");
	  Workbook workbook = WorkbookFactory.create(excelFile);

	  int rowCount=workbook.getSheet("Sheet1").getLastRowNum();

	  int colCount=workbook.getSheet("Sheet1").getRow(0).getLastCellNum();

	  Object[][] data = new Object[rowCount][colCount];
	  for(int i=1;i<=rowCount;i++) {
		  for(int j=0;j<colCount;j++) {
			  data[i-1][j]=workbook.getSheet("Sheet1").getRow(i).getCell(j).toString();
		  }
	  }
	  workbook.close();
    return data;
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
