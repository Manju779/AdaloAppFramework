package com.adalo.app.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SettingAccountPage {

	WebDriver driver;

	public SettingAccountPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//div[@class='profile profile-teal']")
	private WebElement profileicon;

	@FindBy(xpath = "//a[text()='Settings']")
	private WebElement SettingsOpt;

	@FindBy(xpath = "(//button[text()='Edit'])[position()=1]")
	private WebElement TeamNameEditBtn;

	@FindBy(name = "name")
	private WebElement TeamNameEdt;

	@FindBy(xpath = "//button[text()='Save']")
	private WebElement TeamNameSaveBtn;

	@FindBy(xpath = "//span[@class='icon icon-close-big']")
	private WebElement closeicon;

	public void updateTeamName() {
		profileicon.click();
		SettingsOpt.click();
		TeamNameEditBtn.click();
		TeamNameEdt.clear();
		TeamNameEdt.sendKeys("ManjuT");
		TeamNameSaveBtn.click();
		closeicon.click();
	}

	@FindBy(xpath = "(//div[@class='settings-content-row']/h4)[position()=1]")
	private WebElement UTeamName;

	public WebElement getProfileicon() {
		return profileicon;
	}

	public WebElement getSettingsOpt() {
		return SettingsOpt;
	}

	public WebElement getUTeamName() {
		return UTeamName;
	}

	public WebElement getCloseicon() {
		return closeicon;
	}

}
