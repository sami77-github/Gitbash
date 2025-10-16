package com.vtigerpractive.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class OrganizationPage {

	WebDriver driver;
	public OrganizationPage(WebDriver driver){
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	// Search for Organization main Text field
	@FindBy(xpath = "//input[@name='query_string']")
	private WebElement mainSearchTextField;
	
	// Create Organization Image
	@FindBy(xpath = "//img[@title='Create Organization...']")
	private WebElement createOrgImg;
	
	// Search for Organization TextField
	@FindBy(xpath = "//input[@name='search_text']")
	private WebElement searchOrgTextField;
	
	// Search by Drop Down
	@FindBy(xpath = "(//select[@id='bas_searchfield'])[1]")
	private WebElement searchByDropDown;
	
	@FindBy(name = "//input[@name='submit']")
	private WebElement searchOrgbtn;
	
	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getMainSearchTextField() {
		return mainSearchTextField;
	}

	public WebElement getCreateOrgImg() {
		return createOrgImg;
	}

	public WebElement getSearchOrgTextField() {
		return searchOrgTextField;
	}

	public WebElement getSearchByDropDown() {
		return searchByDropDown;
	}

	public WebElement getSearchOrgbtn() {
		return searchOrgbtn;
	}

	// Method to Select the Option from Drop down
	public void selectByName(String text) {
		Select sel = new Select(searchByDropDown);
		sel.selectByVisibleText(text);
	}
}
