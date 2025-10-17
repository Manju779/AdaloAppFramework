package com.adalo.app.appdatabasetest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.adalo.app.generic.baseutility.BaseClass;
import com.adalo.app.generic.webdriverutility.UtilityClassObject;
import com.adalo.app.objectrepositoryutility.CreateNewAppPage;
import com.adalo.app.objectrepositoryutility.DatabasePage;
import com.adalo.app.objectrepositoryutility.HomePage;
import com.aventstack.extentreports.Status;

public class AppDataBaseTest extends BaseClass {

	@Test(groups = "IntegrationTest")
	public void addNewCollectionTest() throws Throwable {
		
		UtilityClassObject.getTest().log(Status.INFO, "Navigate to database module");
		HomePage hp = new HomePage(driver);
		hp.getDatabaseicon().click();

		UtilityClassObject.getTest().log(Status.INFO, "Read Test Script data from Excel File");
		String CollectionName = excelU.getDataFromExcel("Collection", 2, 2);

		UtilityClassObject.getTest().log(Status.INFO, "Add Collection");
		DatabasePage dp = new DatabasePage(driver);
		dp.addCollection(CollectionName);

		Thread.sleep(3000);
		UtilityClassObject.getTest().log(Status.INFO, "Verify of expected result Collection should be added in Database Collections page");
		WebElement CollNames = driver.findElement(By.xpath("//span[text()='" + CollectionName + "']"));
		String Name = CollNames.getText();
		Assert.assertEquals(Name, CollectionName);
	}

	@Test(groups = "SystemTest")
	public void downloadRecordsTest() throws Throwable {
		
		UtilityClassObject.getTest().log(Status.INFO, "Navigate to Appswitcher");
		HomePage hp = new HomePage(driver);
		hp.getAppswitcher().click();

		UtilityClassObject.getTest().log(Status.INFO, "Navigate to Create New App");
		hp.getCreateNewAppBtn().click();

		UtilityClassObject.getTest().log(Status.INFO, "Select the Platform as Mobile, Tablet, & Desktop");
		CreateNewAppPage cnp = new CreateNewAppPage(driver);
		cnp.selectPlatform();

		UtilityClassObject.getTest().log(Status.INFO, "Select the Template");
		cnp.selectTemplate();

		UtilityClassObject.getTest().log(Status.INFO, "Read Test Script data from Excel File");
		String AppName = excelU.getDataFromExcel("Collection", 1, 3);

		UtilityClassObject.getTest().log(Status.INFO, "Enter the App Name and create the App");
		cnp.createApp(AppName);

		String Newapp = driver.getCurrentUrl();
		driver.get(Newapp);

		Thread.sleep(1000);
		hp.getAppswitcher().click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[@class='navbar-dropdown-children']/descendant::div[text()='" + AppName + "']")).click();

		Thread.sleep(1000);
		UtilityClassObject.getTest().log(Status.INFO, "Navigate to database module");
		hp.getDatabaseicon().click();

		UtilityClassObject.getTest().log(Status.INFO, "Read Test Script data from Excel File");
		String CollectionName = excelU.getDataFromExcel("Collection", 1, 2);
		UtilityClassObject.getTest().log(Status.INFO, "Add Collection");
		DatabasePage dp = new DatabasePage(driver);
		dp.addCollection(CollectionName);

		Thread.sleep(1000);
		UtilityClassObject.getTest().log(Status.INFO, "Read Test Script data from Excel File");
		String PropertyName = excelU.getDataFromExcel("Collection", 1, 4);
		UtilityClassObject.getTest().log(Status.INFO, "Add Property inside the Collection");
		dp.createProperty(PropertyName);

		UtilityClassObject.getTest().log(Status.INFO, "Add Records inside the Collection");
		driver.findElement(By.xpath("//span[text()='" + CollectionName + "']/../descendant::button")).click();
		dp.getAddRecordBtn().click();
		Thread.sleep(500);
		driver.findElement(By.xpath("//label[text()='" + PropertyName + "']/../div/textarea")).sendKeys("Mobile");
		dp.getRecordSaveBtn().click();

		UtilityClassObject.getTest().log(Status.INFO, "Download the record in CSV file");
		dp.getDownloadCSVicon().click();
		dp.getDoneBtn().click();
	}

}
