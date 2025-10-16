package com.vtigerpractive.ObjectRepository;


import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.tekpyramid.vtiger.fileutility.PropertiesUtility;

     // Rule 1:Create a Seperate Java Class
public class LoginPage {
	PropertiesUtility pu = new PropertiesUtility();

	//  Rule 2: Object Creation(Object Means WebElement)
	WebDriver driver = null;
	
	// Rule:3 Object Initialization
		public LoginPage(WebDriver driver) {
			this.driver = driver;
			PageFactory.initElements(driver, this);
		}
	@FindBy(name="user_name")
	private WebElement username1;
	
	@FindBy(name="user_password")
	private WebElement Password1;
	
	@FindBy(id="submitbutton")
	private WebElement loginbtn;
	
	
	
	// Rule:4 Object Encapsulation
	public WebElement getUsername1() {
		return getUsername1();
	}

	public WebElement getPassword() {
		return Password1;
	}

	public WebElement getLoginbtn() {
		return loginbtn;
	}

	//Rule: Business Actions
	public void LoginToApp() throws IOException{
		String USERNAME = pu.getDatafromProperties("username");
		String PASSWORD = pu.getDatafromProperties("password");
		username1.sendKeys(USERNAME);
		Password1.sendKeys(PASSWORD);
		loginbtn.click();
	}
}
