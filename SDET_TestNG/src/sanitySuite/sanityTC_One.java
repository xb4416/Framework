package sanitySuite;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class sanityTC_One {
	
	@BeforeTest
	  public void beforeTestRegression() {
		System.out.println("This is before test of sanity test case TC1");		
	  }
	
	@BeforeMethod
	  public void initTest() {
		System.out.println("This is before method of sanity test case TC1");		
	  }
	@Test(priority=1)
	  public void testCaseOneRegression() {
		System.out.println("This is sanity test case one TC1");
		
	  }
	@Test(priority=2)
	  public void testCaseTwoRegression() {
		System.out.println("This is sanity test case two TC1");
	  }
	@Test(priority=3)
	  public void testCaseThreeRegression() {
		System.out.println("This is sanity test case three TC1");
	  }
	@Test(priority=4)
	  public void testCaseFourRegression() {
		System.out.println("This is sanity test case four TC1");
	  }
	@AfterMethod
	  public void afterMethodRegression() {
		System.out.println("This is after method of sanity test case TC1");
	  }
	@AfterTest
	  public void afterTestRegression() {
		System.out.println("This is after test of sanity test case TC1");		
	  }

}
