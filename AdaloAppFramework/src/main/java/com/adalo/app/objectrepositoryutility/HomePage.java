package com.adalo.app.objectrepositoryutility;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.adalo.app.generic.webdriverutility.WebDriverUtility;

public class HomePage extends WebDriverUtility{
WebDriver driver;
	
	public HomePage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//Left bar Web Elements
	
	@FindBy(xpath ="//div[@class='editor-left-nav-add-button-sub']")
	private WebElement AddPanelplusicon;

	public WebElement getAddPanelplusicon() {
		return AddPanelplusicon;
	}
	
	@FindBy(xpath ="//span[@class='icon icon-tune']")
	private WebElement xrayicon;

	public WebElement getXrayicon() {
		return xrayicon;
	}
	
	@FindBy(xpath ="//div[text()='Components']")
	private WebElement AddPanelmsgtext;

	public WebElement getAddPanelmsgtext() {
		return AddPanelmsgtext;
	}
	
	@FindBy(xpath ="//h2[@class='left-panel-title']")
	private WebElement xraymsgtext;

	public WebElement getXraymsgtext() {
		return xraymsgtext;
	}
	
	@FindBy(xpath ="//span[@class='icon icon-screens']")
	private WebElement screensicon;

	public WebElement getScreensicon() {
		return screensicon;
	}
	
	@FindBy(xpath ="//span[@class='icon icon-database-collections']")
	private WebElement databaseicon;

	public WebElement getDatabaseicon() {
		return databaseicon;
	}
	
	@FindBy(xpath ="//span[@class='icon icon-settings']")
	private WebElement settingsicon;
	
	@FindBy(xpath ="(//span[@class='icon icon-expand-vertical'])[position()=2]")
	private WebElement expandicon;
	
	@FindBy(xpath ="//div[text()='Copy / Delete']")
	private WebElement expandicon1;
	
	@FindBy(xpath ="//button[contains(text(),'Delete ')]")
	private WebElement AppDeleteBtn;
	
	public void deleteAppN() throws InterruptedException
	{
		settingsicon.click();
		expandicon.click();
		Thread.sleep(500);
		expandicon1.click();
		AppDeleteBtn.click();
		Alert alert = driver.switchTo().alert();
		alert.sendKeys("Man_J");
		alert.dismiss();
	}
	
	public void deleteApp(String AppName) throws InterruptedException
	{
		settingsicon.click();
		expandicon.click();
		Thread.sleep(1000);
		expandicon1.click();
		AppDeleteBtn.click();
		Alert alert = driver.switchTo().alert();
		alert.sendKeys(AppName);
		alert.accept();
	}
	
	//Top Bar Web Elements
	
	@FindBy(xpath ="//div[@class='navbar-dropdown-container app-switcher']")
	private WebElement appswitcher;
	
	public WebElement getAppswitcher() {
		return appswitcher;
	}

	@FindBy(xpath ="//a[@class='app-switcher-active-link app-switcher-link']")
	private WebElement applink;

	public WebElement getApplink() {
		return applink;
	}

	@FindBy(xpath ="//span[@class='app-switcher-current-app-name']")
	private WebElement currentappname;
	
	public WebElement getCurrentappname() {
		return currentappname;
	}

	public void selectApp()
	{
		appswitcher.click();
		applink.click();
	}
	
	@FindBy(xpath ="//img[@alt='View App']")
	private WebElement ViewAppBtn;
	
	@FindBy(xpath ="//h3[text()='Share Your Test App']")
	private WebElement ShareAppopt;
	
	public void shareApp()
	{
		ViewAppBtn.click();
		ShareAppopt.click();
	}
	
	@FindBy(xpath ="//img[@alt='New App']")
	private WebElement createNewAppBtn;

	public WebElement getCreateNewAppBtn() {
		return createNewAppBtn;
	}
	
	
}
