package com.adalo.app.generic.baseutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import com.adalo.app.generic.fileutility.ExcelUtility;
import com.adalo.app.generic.fileutility.FileUtility;
import com.adalo.app.generic.webdriverutility.UtilityClassObject;
import com.adalo.app.generic.webdriverutility.WebDriverUtility;
import com.adalo.app.objectrepositoryutility.LoginPage;

public class BaseClass {

	public FileUtility fileU=new FileUtility();
	public ExcelUtility excelU=new ExcelUtility();
	public WebDriverUtility webu=new WebDriverUtility();
	public WebDriver driver=null;
	public static WebDriver sdriver=null;
	
	@BeforeClass(groups = {"smokeTest","IntegrationTest","SystemTest"})
	public void configBC() throws Throwable {
		System.out.println("Launch the browser");
		String BROWSER = fileU.getDataFromPropertiesFile("browser");
		if(BROWSER.equals("chrome"))
		{
			driver=new ChromeDriver();
		}
		else if (BROWSER.equals("firefox"))
		{
			driver=new FirefoxDriver();
		}
		else if (BROWSER.equals("edge"))
		{
			driver=new EdgeDriver();
		}
		else {
			driver=new ChromeDriver();
		}
		sdriver=driver;
		UtilityClassObject.setDriver(driver);
	}
	
	@BeforeMethod(groups = {"smakeTest","regressionTest"})
	public void configBM() throws Throwable {
		System.out.println("Login to App");
		String URL = fileU.getDataFromPropertiesFile("url");
		String USER = fileU.getDataFromPropertiesFile("username");
		String PASS = fileU.getDataFromPropertiesFile("password");
		
		LoginPage lp=new LoginPage(driver);
		lp.loginToApp(URL,USER, PASS);
	}
	
	@AfterMethod(groups = {"smakeTest","regressionTest"})
	public void configAM() {
		System.out.println("Logout");
		LoginPage lp=new LoginPage(driver);
		lp.logoutFromApp();
	}
	
	@AfterClass(groups = {"smakeTest","regressionTest"})
	public void configAC() {
		System.out.println("close the browser");
		driver.quit();
	}
	
}
