package PageObjects;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utility.utility;

public class loginPageGuru99 {

	WebDriver driver;
	Properties prop;

	// Load config.properties file
	public void loadConfig() throws IOException {
		try {
			prop = new Properties();
			FileInputStream configFile = new FileInputStream(
					"src\\test\\java\\Resources\\config.properties");
			prop.load(configFile);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	// Create the constructor of the page object class
	public loginPageGuru99(WebDriver driver) throws IOException {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		loadConfig();
	}

	// Webpage Locators

	@FindBy(name = "uid")
	WebElement userName;

	@FindBy(name = "password")
	WebElement password;

	@FindBy(name = "btnLogin")
	WebElement loginButton;

	@FindBy(name = "btnReset")
	WebElement resetButton;

	@FindBy(linkText = "here")
	WebElement clickHereLink;

	// WebElement Actions Methods
	public boolean checkTitle() {
		return utility.checkTitle(driver, prop.getProperty("loginPageTitle"));
	}

	public void enterUserName(String user) {
		userName.sendKeys(user);
	}

	public void enterPassword(String pass) {
		password.sendKeys(pass);
	}

	public void clickLoginButton() {
		loginButton.click();
	}

	public void clickHereLink() {
		clickHereLink.click();
	}

	// Element presence checks
	public boolean isLoginButtonPresent() {
		return utility.checkElementPresence(driver, loginButton, 8);
	}

	public boolean isResetButtonPresent() {
		return utility.checkElementPresence(driver, resetButton, 8);
	}

	public boolean isUserNamePresent() {
		return utility.checkElementPresence(driver, userName, 8);
	}

	public boolean isPasswordPresent() {
		return utility.checkElementPresence(driver, password, 8);
	}

	public boolean isClickHereLinkPresent() {
		return utility.checkElementPresence(driver, clickHereLink, 8);
	}

}
