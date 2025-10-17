package com.adalo.app.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateNewAppPage {

WebDriver driver;
	
	public CreateNewAppPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath ="//div[text()='Mobile, Tablet, & Desktop']")
	private WebElement newappplatformicon;
	
	@FindBy(xpath ="//button[@type='submit']")
	private WebElement platformNextBtn;
	
	public void selectPlatform()
	{
		newappplatformicon.click();
		platformNextBtn.click();
	}
	
	@FindBy(xpath ="(//div[@class='template-select-option-preview'])[3]")
	private WebElement selecttemplate;
	
	@FindBy(xpath ="//button[@type='submit']")
	private WebElement templateNextBtn;
	
	public void selectTemplate()
	{
		selecttemplate.click();
		templateNextBtn.click();
	}
	
	@FindBy(name ="name")
	private WebElement AppNameEdt;
	
	@FindBy(xpath ="//button[@type='submit']")
	private WebElement CreateBtn;
	
	public void createApp(String AppName)
	{
		AppNameEdt.sendKeys(AppName);;
		CreateBtn.click();
	}
}
