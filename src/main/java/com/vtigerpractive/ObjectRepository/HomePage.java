package com.vtigerpractive.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

// Rule:1
public class HomePage {

	WebDriver driver;
	//Rule:3
	public HomePage(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	// Rule:2
	@FindBy(linkText = "Organizations")
	private WebElement OrgLink;
	
	@FindBy(linkText = "Contacts")
	private WebElement ContactLink;
	
	@FindBy(linkText = "javascript:;")
	private WebElement MoreLink;
	
	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
	private WebElement SignOutImg;
	
	@FindBy(xpath = "//a[text()='Sign Out']")
	private WebElement SignOutBtn;
	
	@FindBy(xpath = "//a[text()='Campaigns']")
	private WebElement Campaignslink;
	
	// Rule:4
    public WebDriver getDriver() {
	return driver;
    }
	public WebElement getOrgLink() {
		return OrgLink;
	}

	public WebElement getContactLink() {
		return ContactLink;
	}

	public WebElement getMoreLink() {
		return MoreLink;
	}

	public WebElement getSignOutImg() {
		return SignOutImg;
	}

	public WebElement getSignOutBtn() {
		return SignOutBtn;
	}
	public WebElement getCampaignslink() {
		return Campaignslink;
	}
	
	// Rule:5
	public void clickOrgLink() {
		OrgLink.click();
	} 
	
	public void clickContactLink() {
		ContactLink.click();
	}
	
	public void navigateToCompaignPage() {
		Actions action = new Actions(driver);
		action.moveToElement(MoreLink);
		Campaignslink.click();
	}
	
}
