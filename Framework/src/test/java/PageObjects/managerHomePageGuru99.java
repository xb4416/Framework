package PageObjects;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utility.utility;

public class managerHomePageGuru99 {

	WebDriver driver;
	Properties prop;

	public managerHomePageGuru99(WebDriver driver) throws IOException {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		loadConfig();
	}

	public void loadConfig() throws IOException {
		try {
			prop = new Properties();
			FileInputStream configFile = new FileInputStream(
					"src\\test\\java\\Resources\\config.properties");
			prop.load(configFile);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	// Webpage Locators
	@FindBy(xpath = "//a[text()='Manager']")
	WebElement managerLink;

	@FindBy(xpath = "//a[text()='New Customer']")
	WebElement newCustomerLink;

	// WebElement Actions Methods
	public boolean validateManagerPageTitle() {
		return utility.checkTitle(driver, prop.getProperty("managerHomePageTitle"));
	}

	public boolean isManagerLinkPresent() {
		return utility.checkElementPresence(driver, managerLink, 5);
	}

	public boolean isNewCustomerLinkPresent() {
		return utility.checkElementPresence(driver, newCustomerLink, 5);
	}

}
