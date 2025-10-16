package com.tekpyramid.vtiger.organization;

import java.io.IOException;
import java.time.Duration;
import java.util.Random;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import com.tekpyramid.vtiger.fileutility.ExcelUtility;
import com.tekpyramid.vtiger.fileutility.PropertiesUtility;
import com.vtigerpractive.ObjectRepository.CreateNewOrgPage;
import com.vtigerpractive.ObjectRepository.HomePage;
import com.vtigerpractive.ObjectRepository.LoginPage;
import com.vtigerpractive.ObjectRepository.OrganizationPage;

import baseclass.BaseClass;

public class CreateOrganizaton extends BaseClass {
	Random random = new Random();
	@Test
	public void CreateOrgTest() throws EncryptedDocumentException, IOException {
		hp.getOrgLink().click();
		OrganizationPage op = new OrganizationPage(driver);
		op.getCreateOrgImg().click();
		CreateNewOrgPage cp = new CreateNewOrgPage(driver);
		ExcelUtility eu = new ExcelUtility();
		String orgName = eu.getDataFromExcel("Sheet1", 1, 2);
		int randomInt = random.nextInt();
		cp.getOrgNameTextField().sendKeys(orgName + randomInt);
		
	}
	
	@Test
	public void createOrgWithIndustry() throws EncryptedDocumentException, IOException {
		
		hp.getOrgLink().click();
		OrganizationPage op = new OrganizationPage(driver);
		op.getCreateOrgImg().click();
		CreateNewOrgPage cnop = new CreateNewOrgPage(driver);
		ExcelUtility eu = new ExcelUtility();
		String orgName = eu.getDataFromExcel("Sheet1", 1, 2);
		int randomInt = random.nextInt();
		cnop.getOrgNameTextField().sendKeys(orgName + randomInt);
		WebElement industryDropDown = cnop.getIndustryDropDown();
		WebElement TypeDropDown = cnop.getTypeDropDown();
		Select sel = new Select(industryDropDown);
		sel.selectByValue("Energy");
		Select sel1 = new Select(TypeDropDown);
		sel1.selectByValue("Press");
		cnop.getSaveBtn().click();
	}
}
