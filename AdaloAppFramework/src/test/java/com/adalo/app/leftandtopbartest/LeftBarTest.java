package com.adalo.app.leftandtopbartest;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.adalo.app.generic.baseutility.BaseClass;
import com.adalo.app.generic.webdriverutility.UtilityClassObject;
import com.adalo.app.objectrepositoryutility.AddMemberPage;
import com.adalo.app.objectrepositoryutility.HomePage;
import com.aventstack.extentreports.Status;

public class LeftBarTest extends BaseClass {

	@Test(groups = "smokeTest")
	public void clickonAddPanelTest() throws Throwable {
		
		UtilityClassObject.getTest().log(Status.INFO, "Navigate to AddPanel module");
		HomePage hp = new HomePage(driver);
		hp.getAddPanelplusicon().click();
		hp.getAddPanelplusicon().click();
		
		Thread.sleep(1000);
		UtilityClassObject.getTest().log(Status.INFO, "Verify of expected result Add Panel page shoulg be displayed");
		String actName = hp.getAddPanelmsgtext().getText();
		Assert.assertEquals(actName, "Components");
	}

	@Test(groups = "smokeTest")
	public void clickonXRayTest() throws Throwable {
		
		UtilityClassObject.getTest().log(Status.INFO, "Navigate to X-Ray module");
		HomePage hp = new HomePage(driver);
		hp.getXrayicon().click();

		UtilityClassObject.getTest().log(Status.INFO, "Verify of expected result X-Ray page should be displayed");
		String actName = hp.getXraymsgtext().getText();
		Assert.assertEquals(actName, "Audit Your App");
	}

	@Test(groups = "SystemTest")
	public void addTeamMemberTest() throws Throwable {

		UtilityClassObject.getTest().log(Status.INFO, "Navigate to Appswitcher and select the App");
		HomePage hp = new HomePage(driver);
		hp.selectApp();

		UtilityClassObject.getTest().log(Status.INFO, "Navigate to Setting and App Access and Add the Team Members");
		AddMemberPage ap = new AddMemberPage(driver);
		ap.addTeamMember();

		UtilityClassObject.getTest().log(Status.INFO, "Verify of expected result User should be come back to Home page");
		// Verify of expected result (User should be come back to "Home" page)
		String HpmeP = ap.getAdaloLogo().getText();
		Assert.assertEquals(HpmeP, "Adalo");

	}

}
