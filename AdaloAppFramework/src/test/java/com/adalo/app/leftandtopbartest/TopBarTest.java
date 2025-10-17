package com.adalo.app.leftandtopbartest;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.adalo.app.generic.baseutility.BaseClass;
import com.adalo.app.generic.webdriverutility.UtilityClassObject;
import com.adalo.app.objectrepositoryutility.HomePage;
import com.adalo.app.objectrepositoryutility.SettingAccountPage;
import com.aventstack.extentreports.Status;

public class TopBarTest extends BaseClass {

	@Test(groups = "smokeTest")
	public void shareYourAppTest() {
		
		UtilityClassObject.getTest().log(Status.INFO, "Navigate to View App and click on Share Your Test App");
		HomePage hp = new HomePage(driver);
		hp.shareApp();

		UtilityClassObject.getTest().log(Status.INFO, "Verify of expected result Share Your App page should be displayed");
		webu.switchToTabOnURL(driver, "manju-js-team");
		String text = driver.findElement(By.xpath("//div[text()='Little Shop']")).getText();
		Assert.assertEquals(text, "Little Shop");
		webu.switchToTabOnURL(driver, "app.adalo.com/apps");
	}

	@Test(groups = "IntegrationTest")
	public void updateTeamNameTest() throws Throwable {

		UtilityClassObject.getTest().log(Status.INFO, "Navigate to Appswitcher and select the App");
		HomePage hp = new HomePage(driver);
		hp.selectApp();

		UtilityClassObject.getTest().log(Status.INFO, "Navigate to Profile Setting and update Team Name");
		SettingAccountPage sap = new SettingAccountPage(driver);
		sap.updateTeamName();

		UtilityClassObject.getTest().log(Status.INFO, "Verify of expected result User should be come back to Home page)");
		sap.getProfileicon().click();
		sap.getSettingsOpt().click();
		String TeamName = sap.getUTeamName().getText();
		Assert.assertEquals(TeamName, "ManjuT");
		sap.getCloseicon().click();
	}
}
