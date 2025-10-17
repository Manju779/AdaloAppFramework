package com.adalo.app.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DatabasePage {

	WebDriver driver;

	public DatabasePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//div[@type='contained']")
	private WebElement AddToDatabaseBtn;

	@FindBy(xpath = "//span[text()='Add Collection']")
	private WebElement AddCollectionicon;

	@FindBy(xpath = "//input[@id='name']")
	private WebElement CollectionnameEdt;

	@FindBy(xpath = "//button[text()='Add']")
	private WebElement AddBtn;

	public void addCollection(String CollectionName) {
		AddToDatabaseBtn.click();
		AddCollectionicon.click();
		CollectionnameEdt.sendKeys(CollectionName);
		AddBtn.click();
	}

	@FindBy(xpath = "//button[text()='Add Property']")
	private WebElement AddPropertyBtn;

	@FindBy(xpath = "//span[text()='Text']")
	private WebElement AddPropertyText;

	@FindBy(name = "name")
	private WebElement PropertyNameEdt;

	@FindBy(xpath = "//button[text()='Save']")
	private WebElement SaveBtn;

	public void createProperty(String PropertyName) throws InterruptedException {
		AddPropertyBtn.click();
		AddPropertyText.click();
		Thread.sleep(1000);
		PropertyNameEdt.clear();
		Thread.sleep(1000);
		PropertyNameEdt.sendKeys(PropertyName);
		Thread.sleep(500);
		SaveBtn.click();
	}

	@FindBy(xpath = "//a[@type='contained']")
	private WebElement AddRecordBtn;

	@FindBy(xpath = "//button[text()='Save']")
	private WebElement RecordSaveBtn;

	public WebElement getAddRecordBtn() {
		return AddRecordBtn;
	}

	public WebElement getRecordSaveBtn() {
		return RecordSaveBtn;
	}

	@FindBy(xpath = "//span[@class='icon icon-export-csv']")
	private WebElement downloadCSVicon;

	public WebElement getDownloadCSVicon() {
		return downloadCSVicon;
	}

	@FindBy(xpath = "//button[text()='Done']")
	private WebElement DoneBtn;

	public WebElement getDoneBtn() {
		return DoneBtn;
	}

}
