package Utility;

import java.io.FileInputStream;
import java.time.Duration;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class utility {

	// Method to check if the current page title matches the expected title
	public static boolean checkTitle(WebDriver driver, String expectedTitle) {
		boolean result = true;
		try {
			String actualTitle = driver.getTitle();
			return expectedTitle.equals(actualTitle);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			result = false;
			e.printStackTrace();
		}
		return result;
	}

	// Method to check if the current URL matches the expected URL
	public static boolean checkURL(WebDriver driver, String expectedURL) {
		String actualURL = driver.getCurrentUrl();
		return expectedURL.equals(actualURL);
	}

	// Method to check the weblement present on the UI of a webpage and wait for a specified duration
	public static boolean checkElementPresence(WebDriver driver, WebElement pageElement, int waitTimeInSeconds) {
		boolean result = true;
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(waitTimeInSeconds));
			wait.until(ExpectedConditions.visibilityOf(pageElement));
		} catch (Exception e) {
			// catch block
			result = false;
			e.printStackTrace();
		}
		return result;
	}

	// Methord to read login data from excel sheet and return as 2D object array
	public static String[] checkLogin(String sheetName) {

	    String[] data = null;

	    try {
	        FileInputStream excelFile = new FileInputStream("src\\test\\java\\Resources\\TestData.xlsx");
	        Workbook workbook = WorkbookFactory.create(excelFile);

            Sheet sheet = workbook.getSheet(sheetName);
            Row row = sheet.getRow(1);   // ONLY one credential

            int colCount = row.getLastCellNum();
            data = new String[colCount];

            for (int i = 0; i < colCount; i++) {
                data[i] = row.getCell(i).toString().trim();
            }

            workbook.close();
	        excelFile.close();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return data;
	}

}
