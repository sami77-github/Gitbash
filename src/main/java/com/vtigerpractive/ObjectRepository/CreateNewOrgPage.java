package com.vtigerpractive.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateNewOrgPage {

	WebDriver driver;
	public CreateNewOrgPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(name = "accountname")
	private WebElement OrgNameTextField;
	
	@FindBy(xpath = "(//input[@title='Save [Alt+S]'])[1]")
	private WebElement saveBtn;
	
	@FindBy(name = "industry")
	private WebElement IndustryDropDown;
	
	@FindBy(name = "accounttype")
	private WebElement TypeDropDown;
	
	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public void setSaveBtn(WebElement saveBtn) {
		this.saveBtn = saveBtn;
	}

	public WebElement getOrgNameTextField() {
		return OrgNameTextField;
	}
	
	public WebElement getIndustryDropDown() {
		return IndustryDropDown;
	}
	
	public WebElement getTypeDropDown() {
		return TypeDropDown;
	}
	
}
