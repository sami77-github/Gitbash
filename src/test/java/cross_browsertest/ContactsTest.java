package cross_browsertest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

import baseclass.BaseClass_forParallelExecution;
import baseclass_grorpexecution.BaseClass;

public class ContactsTest extends BaseClass {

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
