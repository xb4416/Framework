package regressionSuite;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class regressionTC_Two {
	
	@BeforeTest
	  public void beforeTestRegression() {
		System.out.println("This is before test of regression test case TC2");		
	  }
	
	@BeforeMethod
	  public void initTest() {
		System.out.println("This is before method of regression test case TC2");		
	  }
	@Test(priority=1)
	  public void testCaseOneRegression() {
		System.out.println("This is regression test case one TC2");
		
	  }
	@Test(priority=2)
	  public void testCaseTwoRegression() {
		System.out.println("This is regression test case two TC2");
	  }
	@Test(priority=3)
	  public void testCaseThreeRegression() {
		System.out.println("This is regression test case three TC2");
	  }
	@Test(priority=4)
	  public void testCaseFourRegression() {
		System.out.println("This is regression test case four TC2");
	  }
	@AfterMethod
	  public void afterMethodRegression() {
		System.out.println("This is after method of regression test case TC2");
	  }
	@AfterTest
	  public void afterTestRegression() {
		System.out.println("This is after test of regression test case TC2");		
	  }

}
