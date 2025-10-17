package com.adalo.app.objectrepositoryutility;
/**
 * @author SAMAR
 * Login Page POM Class
 */

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.adalo.app.generic.webdriverutility.WebDriverUtility;

public class LoginPage extends WebDriverUtility{
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//Login Web Elements
	
	@FindBy(name="email")
	private WebElement usernameEdt;
	
	@FindBy(name="password")
	private WebElement passwordEdt;
	
	@FindBy(xpath ="//button[text()='Sign In']")
	private WebElement signinBtn;
	
	public void loginToApp(String url,String username, String password)
	{
		driver.manage().window().maximize();
		waitForPageToLoad(driver);
		driver.get(url);
		usernameEdt.sendKeys(username);
		passwordEdt.sendKeys(password);
		signinBtn.click();
	}
	
	//Logout Web Elements
	
	@FindBy(xpath ="//div[@class='profile profile-teal']")
	private WebElement profileicon;
	
	@FindBy(xpath ="//a[text()='Sign Out']")
	private WebElement signoutBtn;
	
	public void logoutFromApp()
	{
		profileicon.click();
		signoutBtn.click();
	}
}
