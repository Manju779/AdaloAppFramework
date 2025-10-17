package com.adalo.app.appcreatedeletetest;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.adalo.app.generic.baseutility.BaseClass;
import com.adalo.app.generic.webdriverutility.UtilityClassObject;
import com.adalo.app.objectrepositoryutility.CreateNewAppPage;
import com.adalo.app.objectrepositoryutility.HomePage;
import com.aventstack.extentreports.Status;

public class AppCreateAndDeleteTest extends BaseClass {

	@Test(groups = "IntegrationTest")
	public void deleteAppNTest() throws Throwable {

		UtilityClassObject.getTest().log(Status.INFO, "Navigate to Appswitcher and select the App");
		HomePage hp = new HomePage(driver);
		hp.selectApp();
		
		UtilityClassObject.getTest().log(Status.INFO, "Navigate to Setting and delete the app by cliking on Cancel button");
		hp.deleteAppN();

		Thread.sleep(2000);
		UtilityClassObject.getTest().log(Status.INFO, "Verify of expected result (App should not be deleted from App Switcher)");
		hp.selectApp();
		String AppName = hp.getCurrentappname().getText();
		Assert.assertEquals(AppName, "Man_J");
	}

	@Test(groups = "SystemTest")
	public void createAndDeleteAppTest() throws Throwable {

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
		String AppName = excelU.getDataFromExcel("Collection", 2, 3);

		UtilityClassObject.getTest().log(Status.INFO, "Enter the App Name and create the App");
		cnp.createApp(AppName);

		String Newapp = driver.getCurrentUrl();
		driver.get(Newapp);

		Thread.sleep(1000);
		hp.getAppswitcher().click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[@class='navbar-dropdown-children']/descendant::div[text()='" + AppName + "']")).click();

		UtilityClassObject.getTest().log(Status.INFO, "Navigate to Setting and delete the app");
		hp.deleteApp(AppName);

		Thread.sleep(2000);
		UtilityClassObject.getTest().log(Status.INFO, "Verify of expected result App should be deleted from App Switcher");
		hp.getAppswitcher().click();
		List<WebElement> Apps = driver.findElements(By.xpath("//div[@class='navbar-dropdown-children']"));
		for (WebElement CAppName : Apps) {
			String AName = CAppName.getText();
			Assert.assertNotEquals(AName, AppName);
		}
	}
}
