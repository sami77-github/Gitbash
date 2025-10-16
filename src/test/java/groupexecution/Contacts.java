package groupexecution;

import org.testng.annotations.Test;

import baseclass_grorpexecution.BaseClass;

public class Contacts extends BaseClass {

	@Test(groups = "smoke")
	public void createContact() {
		System.out.println("createContact");
	}
	
	@Test(groups = "Regression")
	public void createContactWithDate() {
		System.out.println("createContactWithDate");
	}
	
	@Test(groups = "Regression")
	public void createContactWithOrg() {
		System.out.println("createContactWithOrg");
	}
	
}
