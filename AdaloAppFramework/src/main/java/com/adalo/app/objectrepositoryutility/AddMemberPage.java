package com.adalo.app.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddMemberPage {

	WebDriver driver;

	public AddMemberPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[@class='icon icon-settings']")
	private WebElement settingsicon;

	@FindBy(xpath = "(//span[@class='icon icon-expand-vertical'])[position()=2]")
	private WebElement expandicon;

	@FindBy(xpath = "//div[text()='App Access']")
	private WebElement AppAccessOpt;

	@FindBy(xpath = "//span[text()='Add Team Member']")
	private WebElement AddTeamMemberOpt;

	@FindBy(xpath = "//i[text()='Invite New Team Members...']")
	private WebElement InviteNewTeamMembersOpt;

	@FindBy(name = "email")
	private WebElement emailEdt;

	@FindBy(xpath = "//span[@class='multi-select-menu-value']")
	private WebElement selectDD;

	@FindBy(xpath = "//div[@title='No']")
	private WebElement NoOpt;

	@FindBy(xpath = "//button[@type='submit']")
	private WebElement SendInviteBtn;

	@FindBy(xpath = "//button[text()='Back']")
	private WebElement BackBtn;

	public void addTeamMember() throws InterruptedException {
		settingsicon.click();
		expandicon.click();
		Thread.sleep(500);
		AppAccessOpt.click();
		AddTeamMemberOpt.click();
		InviteNewTeamMembersOpt.click();
		emailEdt.sendKeys("samar.jn@gmail.com");
		selectDD.click();
		NoOpt.click();
		SendInviteBtn.click();
		BackBtn.click();
	}

	@FindBy(xpath = "//div[text()='Adalo']")
	private WebElement AdaloLogo;

	public WebElement getAdaloLogo() {
		return AdaloLogo;
	}

}
