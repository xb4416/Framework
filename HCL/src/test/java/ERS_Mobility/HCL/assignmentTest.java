package ERS_Mobility.HCL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class assignmentTest {
	WebDriver driver;
  @Test
  public void validatetitle() {
	  String title="Guru99 Bank Home Page";
	  String url="http://www.demo.guru99.com/V4/";
	  driver.get(url);
	  String actualtitle=driver.getTitle();
	  if(actualtitle.contentEquals(title)) {
		  System.out.println("Title is matched: "+actualtitle);
	  }
	  else {
		  System.out.println("Title is not matched. Actual title is: "+actualtitle);
	  }
	 
  }
  @BeforeMethod
  public void setup() {
	  driver = new ChromeDriver();
	  driver.get("http://www.demo.guru99.com/V4/");
	  driver.manage().window().maximize();
  }
  @AfterMethod
  public void teardown() {
	  driver.quit();
  }
}
