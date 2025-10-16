package com.vtigerpractive.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactsPage {

	WebDriver driver;
	ContactsPage(WebDriver driver){
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	// Main Search Bar
	@FindBy(name = "//input[@name='query_string']")
	private WebElement MainSearchBar;
	
	// Contact Search 
		@FindBy(name = "search_text")
		private WebElement SearchForContactTextField;
		
		// Main Search Bar
		@FindBy(xpath = "(//select[@name='search_field'])[1]")
		private WebElement SearchForContactDropDown;
		
		@FindBy(name = "submit")
		private WebElement SearchForContactBtn;
		
		public WebDriver getDriver() {
			return driver;
		}

		public WebElement getMainSearchBar() {
			return MainSearchBar;
		}

		public WebElement getSearchForContactTextField() {
			return SearchForContactTextField;
		}

		public WebElement getSearchForContactDropDown() {
			return SearchForContactDropDown;
		}

		public WebElement getSearchForContactBtn() {
			return SearchForContactBtn;
		}
		
}
