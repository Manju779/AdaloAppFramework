package com.adalo.app.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ScreenPage {
	
		WebDriver driver;
			
			public ScreenPage(WebDriver driver)
			{
				this.driver=driver;
				PageFactory.initElements(driver, this);
			}
			
			//Left bar Web Elements
			
			@FindBy(xpath ="(//span[text()='Category'])[position()=2]")
			private WebElement CategoryScreen;
			
			@FindBy(xpath ="//span[text()='Add Component']")
			private WebElement AddComponentBtn;
			
			@FindBy(xpath ="//span[text()='Text']")
			private WebElement TextComponent;
			
			//@FindBy(xpath ="(//*[local-name()='svg' and @class='canvas-objects']/*[name()='g']/*[name()='rect'])[9]")
			@FindBy(xpath ="(//*[local-name()='svg' and @class='canvas-objects']/*[name()='g']/*[name()='rect']/following-sibling::*[name()='g'])[13]")
			private WebElement TextComponentdrop;
			
			public void addComponent()
			{
				CategoryScreen.click();
				AddComponentBtn.click();
				TextComponent.click();
				TextComponentdrop.click();
			}
					
}
