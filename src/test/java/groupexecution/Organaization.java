package groupexecution;

import org.testng.annotations.Test;

import baseclass_grorpexecution.BaseClass;

public class Organaization extends BaseClass {

	@Test(groups = "smoke")
	public void CreateOrg() {
		System.out.println("CreateOrg");
	}
	
	@Test(groups = "Regression")
	public void CreateOrgWithPhno() {
		System.out.println("CreateOrgWithPhno");
	}
	
	@Test(groups = "Regression")
	public void CreateOrgWithIndustry() {
		System.out.println("CreateOrgWithIndustry");
	}
}
